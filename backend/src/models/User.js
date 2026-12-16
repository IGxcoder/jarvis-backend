const { Schema, model } = require('mongoose');

const UserSchema = new Schema({
  email: { type: String, required: true, unique: true },
  password: { type: String, required: true },
  name: { type: String, default: 'User' },
  resumePath: { type: String },
  gmailConnected: { type: Boolean, default: false },
  githubToken: { type: String },
  createdAt: { type: Date, default: Date.now },
});

module.exports = model('User', UserSchema);
