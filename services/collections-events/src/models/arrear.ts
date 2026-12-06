export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Arrear {
  id: string;
  attempts: number;
  currency: string;
  createdAt?: string;
  branchCode: string;
  channel: string;
  riskBand?: string;
  accountId: string;
  approvedBy: string;
  limitAmount?: number;
  amount: number;
  term: number;
  active?: boolean;
  expiryDate: string;
  region: string;
  customerId?: string;
  reasonCode: string;
  dueDate: string;
  reference?: string;
  priority: number;
  externalId: string;
}
