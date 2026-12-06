export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Valuation {
  id: string;
  feeAmount: number;
  effectiveDate: string;
  attempts?: number;
  accountId: string;
  term: number;
  riskBand?: string;
  status: string;
  branchCode: string;
  approvedBy?: string;
  customerId: string;
  score: number;
  currency?: string;
  limitAmount: number;
  reasonCode: string;
  productCode?: string;
  createdAt: string;
  amount: number;
  note?: string;
  channel: string;
  dueDate: string;
}
