export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Valuation {
  id: string;
  externalId: string;
  term: number;
  score?: number;
  expiryDate: string;
  active: boolean;
  currency?: string;
  createdAt: string;
  riskBand: string;
  region?: string;
  branchCode: string;
  channel: string;
  reasonCode?: string;
  feeAmount: number;
  priority: number;
  reference?: string;
  amount: number;
  ratePercent: number;
  status?: string;
  approvedBy: string;
  effectiveDate: string;
}
