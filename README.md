# Jarvis AI Assistant

A futuristic personal AI assistant platform with:
- Email automation (HR job applications with resume attachment & scheduled send)
- AI coding agent (auto-contributes to AI/ML projects)
- Task management (phone-controlled, always active)
- Android app (lock screen, voice active, Jarvis 3D UI)
- Cloud backend (always running)

## Structure
- backend/ - Node.js cloud server
- ai-services/ - Email, Coding, Task AI services
- mobile/ - Android app
- web/ - Jarvis 3D web UI
- shared/ - Shared types
- deploy/ - Deployment configs

## Setup
1. Copy .env.example to .env and fill API keys
2. cd backend && npm install
3. npm start

## API Keys (Keep Private)
- OPENAI_API_KEY
- GMAIL_APP_PASSWORD
- JWT_SECRET
- GITHUB_TOKEN
