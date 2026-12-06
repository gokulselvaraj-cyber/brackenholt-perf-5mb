export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface PriceBook {
  id: string;
  channel: string;
  limitAmount: number;
  amount?: number;
  updatedAt: string;
  accountId: string;
  riskBand?: string;
  dueDate: string;
  currency: string;
  customerId?: string;
  note: string;
  term: number;
  externalId?: string;
  feeAmount: number;
  status: string;
  effectiveDate?: string;
  reasonCode: string;
  region: string;
  expiryDate?: string;
  ratePercent: number;
  approvedBy: string;
}
