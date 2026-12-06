export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Product {
  id: string;
  reference: string;
  updatedAt: string;
  accountId?: string;
  expiryDate: string;
  currency: string;
  channel?: string;
  region: string;
  score: number;
  dueDate?: string;
  feeAmount: number;
  approvedBy: string;
  effectiveDate?: string;
  riskBand: string;
  limitAmount: number;
  externalId?: string;
  term: number;
  ratePercent: number;
  priority?: number;
  createdAt: string;
  status: string;
}
