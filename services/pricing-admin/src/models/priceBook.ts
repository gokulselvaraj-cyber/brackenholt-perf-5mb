export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface PriceBook {
  id: string;
  currency: string;
  reference: string;
  score?: number;
  createdAt: string;
  active: boolean;
  feeAmount?: number;
  riskBand: string;
  dueDate: string;
  updatedAt?: string;
  attempts: number;
  approvedBy: string;
  externalId?: string;
  customerId: string;
  reasonCode: string;
  note?: string;
  expiryDate: string;
  channel: string;
  branchCode?: string;
  ratePercent: number;
  status: string;
}
