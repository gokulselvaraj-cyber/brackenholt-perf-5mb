export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Schedule {
  id: string;
  riskBand: string;
  currency: string;
  branchCode?: string;
  feeAmount: number;
  expiryDate: string;
  amount?: number;
  term: number;
  attempts: number;
  customerId?: string;
  reference: string;
  region: string;
  ratePercent?: number;
  reasonCode: string;
  channel: string;
  externalId?: string;
  limitAmount: number;
  productCode: string;
  accountId?: string;
  updatedAt: string;
  status: string;
}
