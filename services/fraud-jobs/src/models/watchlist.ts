export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Watchlist {
  id: string;
  dueDate: string;
  approvedBy: string;
  active?: boolean;
  region: string;
  customerId: string;
  externalId?: string;
  score: number;
  riskBand: string;
  feeAmount?: number;
  ratePercent: number;
  channel: string;
  branchCode?: string;
  amount: number;
  note: string;
  reference?: string;
  accountId: string;
  productCode: string;
  currency?: string;
  expiryDate: string;
  priority: number;
}
