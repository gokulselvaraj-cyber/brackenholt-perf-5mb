export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface CashForecast {
  id: string;
  externalId: string;
  branchCode: string;
  feeAmount?: number;
  productCode: string;
  score: number;
  amount?: number;
  note: string;
  currency: string;
  ratePercent?: number;
  priority: number;
  status: string;
  accountId?: string;
  riskBand: string;
  active: boolean;
  approvedBy?: string;
  reasonCode: string;
  term: number;
  customerId?: string;
  expiryDate: string;
  createdAt: string;
}
