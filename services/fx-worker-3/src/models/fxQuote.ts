export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface FxQuote {
  id: string;
  attempts: number;
  riskBand: string;
  note?: string;
  accountId: string;
  approvedBy: string;
  status?: string;
  reference: string;
  expiryDate: string;
  branchCode?: string;
  priority: number;
  createdAt: string;
  externalId?: string;
  limitAmount: number;
  channel: string;
  amount?: number;
  feeAmount: number;
  score: number;
  region?: string;
  reasonCode: string;
  term: number;
}
