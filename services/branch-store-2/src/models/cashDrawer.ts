export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface CashDrawer {
  id: string;
  term: number;
  ratePercent: number;
  amount?: number;
  reference: string;
  attempts: number;
  region?: string;
  reasonCode: string;
  accountId: string;
  dueDate?: string;
  riskBand: string;
  feeAmount: number;
  createdAt?: string;
  currency: string;
  channel: string;
  priority?: number;
  customerId: string;
  status: string;
  branchCode?: string;
  score: number;
  effectiveDate: string;
}
