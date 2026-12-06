export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Watchlist {
  id: string;
  branchCode: string;
  createdAt: string;
  approvedBy?: string;
  reasonCode: string;
  accountId: string;
  amount?: number;
  term: number;
  ratePercent: number;
  note?: string;
  status: string;
  expiryDate: string;
  active?: boolean;
  riskBand: string;
  productCode: string;
  score?: number;
  effectiveDate: string;
  feeAmount: number;
  externalId?: string;
  updatedAt: string;
  priority: number;
}
