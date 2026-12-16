const router = require('express').Router();
const nodemailer = require('nodemailer');
const cron = require('node-cron');
const { OpenAI } = require('openai');

const openai = new OpenAI({ apiKey: process.env.OPENAI_API_KEY });

// Gmail Transporter
const transporter = nodemailer.createTransport({
  service: 'gmail',
  auth: { user: process.env.GMAIL_USER, pass: process.env.GMAIL_APP_PASSWORD },
});

// Find HR emails from company websites (mock/automation)
router.post('/find-hr', async (req, res) => {
  try {
    const { company, position } = req.body;
    // In production, scrape LinkedIn/company career pages
    const hrEmails = [
      `hr@${company.toLowerCase().replace(' ', '')}.com`,
      `careers@${company.toLowerCase().replace(' ', '')}.com`,
      `jobs@${company.toLowerCase().replace(' ', '')}.com`
    ];
    res.json({ company, position, hrEmails });
  } catch (err) {
    res.status(500).json({ error: err.message });
  }
});

// Write formal job application email
router.post('/write-email', async (req, res) => {
  try {
    const { company, position, candidateName, skills } = req.body;
    const completion = await openai.chat.completions.create({
      model: 'gpt-4',
      messages: [
        { role: 'system', content: 'Write a formal professional job application email.' },
        { role: 'user', content: `Write a formal email to HR at ${company} applying for ${position}. Candidate: ${candidateName}. Skills: ${skills}. Keep it professional and concise.` }
      ],
    });
    const emailBody = completion.choices[0].message.content;
    res.json({ emailBody, to: `hr@${company.toLowerCase().replace(' ', '')}.com`, subject: `Application for ${position} - ${candidateName}` });
  } catch (err) {
    res.status(500).json({ error: err.message });
  }
});

// Schedule send at 9:00 AM with resume attachment
router.post('/schedule-send', async (req, res) => {
  try {
    const { to, subject, body, resumePath, sendTime = '09:00' } = req.body;
    const [hour, minute] = sendTime.split(':');
    const cronExpr = `${minute} ${hour} * * *`;

    cron.schedule(cronExpr, async () => {
      try {
        await transporter.sendMail({
          from: process.env.GMAIL_USER,
          to,
          subject,
          text: body,
          attachments: resumePath ? [{ path: resumePath }] : [],
        });
        console.log('Email sent at scheduled time:', new Date().toISOString());
      } catch (err) {
        console.error('Send error:', err);
      }
    });

    res.json({ success: true, message: `Email scheduled for ${sendTime} daily` });
  } catch (err) {
    res.status(500).json({ error: err.message });
  }
});

module.exports = router;
