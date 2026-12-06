export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Beneficiary {
  id: string;
  region: string;
  ratePercent: number;
  updatedAt?: string;
  productCode: string;
  note: string;
  active?: boolean;
  status: string;
  externalId: string;
  reasonCode?: string;
  accountId: string;
  riskBand: string;
  score?: number;
  currency: string;
  customerId: string;
  feeAmount?: number;
  priority: number;
  branchCode: string;
  limitAmount?: number;
  channel: string;
  createdAt: string;
}
