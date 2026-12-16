const router = require('express').Router();
const { OpenAI } = require('openai');

const openai = new OpenAI({ apiKey: process.env.OPENAI_API_KEY });

// Task execution from phone commands
router.post('/execute', async (req, res) => {
  try {
    const { command, deviceId } = req.body;
    const completion = await openai.chat.completions.create({
      model: 'gpt-4',
      messages: [
        { role: 'system', content: 'You are Jarvis, a personal AI assistant that controls Android devices. Execute commands like screenshot, call, message, settings, etc.' },
        { role: 'user', content: `Execute this command on Android device ${deviceId}: ${command}. Return action and result.` }
      ],
    });
    const result = completion.choices[0].message.content;
    res.json({ command, result, executedAt: new Date().toISOString(), deviceId });
  } catch (err) {
    res.status(500).json({ error: err.message });
  }
});

// Get task list
router.get('/list', (req, res) => {
  res.json({ tasks: [], message: 'Task manager active' });
});

module.exports = router;
