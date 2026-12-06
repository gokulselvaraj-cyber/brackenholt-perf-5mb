export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Report {
  id: string;
  channel: string;
  limitAmount: number;
  productCode?: string;
  active: boolean;
  priority: number;
  effectiveDate?: string;
  branchCode: string;
  attempts: number;
  createdAt?: string;
  externalId: string;
  currency: string;
  expiryDate?: string;
  customerId: string;
  updatedAt: string;
  status?: string;
  reference: string;
  region: string;
  reasonCode?: string;
  ratePercent: number;
  riskBand: string;
}
