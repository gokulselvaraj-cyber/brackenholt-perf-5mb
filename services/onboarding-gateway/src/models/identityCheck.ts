export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface IdentityCheck {
  id: string;
  attempts: number;
  reasonCode: string;
  customerId?: string;
  score: number;
  ratePercent: number;
  branchCode?: string;
  note: string;
  riskBand: string;
  status?: string;
  updatedAt: string;
  accountId: string;
  reference?: string;
  term: number;
  feeAmount: number;
  priority?: number;
  externalId: string;
  dueDate: string;
  approvedBy?: string;
  channel: string;
  createdAt: string;
}
