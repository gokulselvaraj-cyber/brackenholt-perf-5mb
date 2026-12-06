export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface RewardAccount {
  id: string;
  currency: string;
  priority: number;
  reference?: string;
  expiryDate: string;
  riskBand: string;
  createdAt?: string;
  attempts: number;
  status: string;
  productCode?: string;
  externalId: string;
  term: number;
  note?: string;
  dueDate: string;
  approvedBy: string;
  accountId?: string;
  region: string;
  reasonCode: string;
  channel?: string;
  customerId: string;
  limitAmount: number;
}
