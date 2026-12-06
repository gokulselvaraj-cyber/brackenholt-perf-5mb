export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface LiquidityPosition {
  id: string;
  region: string;
  term: number;
  reasonCode?: string;
  updatedAt: string;
  status: string;
  note?: string;
  externalId: string;
  active: boolean;
  productCode?: string;
  customerId: string;
  expiryDate: string;
  accountId?: string;
  dueDate: string;
  feeAmount: number;
  ratePercent?: number;
  limitAmount: number;
  effectiveDate: string;
  riskBand?: string;
  channel: string;
  amount: number;
}
