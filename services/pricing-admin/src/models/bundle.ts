export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Bundle {
  id: string;
  channel: string;
  term: number;
  currency?: string;
  note: string;
  effectiveDate: string;
  branchCode?: string;
  productCode: string;
  feeAmount: number;
  limitAmount?: number;
  priority: number;
  status: string;
  score?: number;
  updatedAt: string;
  customerId: string;
  approvedBy?: string;
  ratePercent: number;
  expiryDate: string;
  riskBand?: string;
  accountId: string;
  createdAt: string;
}
