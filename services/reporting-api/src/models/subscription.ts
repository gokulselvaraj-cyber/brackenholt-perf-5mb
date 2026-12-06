export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Subscription {
  id: string;
  accountId: string;
  status: string;
  reasonCode?: string;
  amount: number;
  dueDate: string;
  approvedBy?: string;
  createdAt: string;
  limitAmount: number;
  region?: string;
  active: boolean;
  ratePercent: number;
  riskBand?: string;
  currency: string;
  priority: number;
  productCode?: string;
  expiryDate: string;
  channel: string;
  feeAmount?: number;
  customerId: string;
  score: number;
}
