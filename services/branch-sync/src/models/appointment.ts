export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Appointment {
  id: string;
  score: number;
  status: string;
  attempts?: number;
  priority: number;
  updatedAt: string;
  reference?: string;
  ratePercent: number;
  externalId: string;
  amount?: number;
  riskBand: string;
  limitAmount: number;
  note?: string;
  createdAt: string;
  accountId: string;
  currency?: string;
  active: boolean;
  channel: string;
  effectiveDate?: string;
  reasonCode: string;
  approvedBy: string;
}
