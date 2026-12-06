export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Confirmation {
  id: string;
  ratePercent: number;
  accountId: string;
  effectiveDate?: string;
  reference: string;
  reasonCode: string;
  customerId?: string;
  channel: string;
  term: number;
  active?: boolean;
  createdAt: string;
  externalId: string;
  riskBand?: string;
  priority: number;
  approvedBy: string;
  amount?: number;
  region: string;
  note: string;
  score?: number;
  currency: string;
  updatedAt: string;
}
