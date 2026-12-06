export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Netting {
  id: string;
  customerId: string;
  approvedBy: string;
  limitAmount?: number;
  reference: string;
  accountId: string;
  status?: string;
  dueDate: string;
  riskBand: string;
  updatedAt?: string;
  note: string;
  amount: number;
  currency?: string;
  branchCode: string;
  score: number;
  externalId?: string;
  ratePercent: number;
  createdAt: string;
  feeAmount?: number;
  reasonCode: string;
  term: number;
}
