// Shared types between frontend and backend
export interface User {
  id: string;
  email: string;
  name: string;
  resumePath?: string;
  gmailConnected?: boolean;
}

export interface EmailJob {
  company: string;
  position: string;
  hrEmails: string[];
  scheduledTime: string;
  resumePath: string;
}

export interface TaskCommand {
  command: string;
  deviceId: string;
  result: string;
  executedAt: string;
}
