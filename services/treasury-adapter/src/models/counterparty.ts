export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Counterparty {
  id: string;
  branchCode: string;
  riskBand: string;
  effectiveDate?: string;
  accountId: string;
  score: number;
  channel?: string;
  productCode: string;
  reasonCode: string;
  updatedAt?: string;
  amount: number;
  attempts: number;
  dueDate?: string;
  currency: string;
  active: boolean;
  note?: string;
  reference: string;
  limitAmount: number;
  region?: string;
  externalId: string;
  status: string;
}
