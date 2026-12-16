const express = require('express');
const cors = require('cors');
const helmet = require('helmet');
const morgan = require('morgan');
const rateLimit = require('express-rate-limit');
const jwt = require('jsonwebtoken');
const path = require('path');
const http = require('http');
const { Server } = require('socket.io');
require('dotenv').config();

const authRoutes = require('./routes/auth');
const emailRoutes = require('./routes/email');
const codingRoutes = require('./routes/coding');
const taskRoutes = require('./routes/task');

const app = express();
const server = http.createServer(app);
const io = new Server(server, {
  cors: { origin: process.env.FRONTEND_URL || '*', methods: ['GET', 'POST'] }
});

const PORT = process.env.PORT || 5000;

// Middleware
app.use(helmet());
app.use(cors());
app.use(morgan('combined'));
app.use(express.json({ limit: '10mb' }));
app.use(express.urlencoded({ extended: true }));

// Rate limiting
const limiter = rateLimit({ windowMs: 15 * 60 * 1000, max: 100 });
app.use(limiter);

// Socket.io for real-time Jarvis communication
io.on('connection', (socket) => {
  console.log('Jarvis client connected:', socket.id);
  socket.on('disconnect', () => console.log('Jarvis client disconnected:', socket.id));
});
app.set('io', io);

// Auth middleware
const authMiddleware = (req, res, next) => {
  const token = req.headers.authorization?.split(' ')[1];
  if (!token) return res.status(401).json({ error: 'No token' });
  try {
    const decoded = jwt.verify(token, process.env.JWT_SECRET);
    req.user = decoded;
    next();
  } catch (err) {
    res.status(401).json({ error: 'Invalid token' });
  }
};

// Routes
app.use('/api/auth', authRoutes);
app.use('/api/email', authMiddleware, emailRoutes);
app.use('/api/coding', authMiddleware, codingRoutes);
app.use('/api/task', authMiddleware, taskRoutes);

// Health check
app.get('/api/health', (req, res) => {
  res.json({ status: 'active', service: 'jarvis-backend', time: new Date().toISOString() });
});

// Start
server.listen(PORT, '0.0.0.0', () => {
  console.log(`Jarvis Backend running on port ${PORT}`);
});

module.exports = { app, server, io };
