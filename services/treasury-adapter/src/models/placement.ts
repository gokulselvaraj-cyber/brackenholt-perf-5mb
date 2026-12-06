export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Placement {
  id: string;
  channel: string;
  riskBand: string;
  amount?: number;
  productCode: string;
  currency: string;
  region?: string;
  feeAmount: number;
  customerId: string;
  accountId?: string;
  expiryDate: string;
  attempts: number;
  ratePercent?: number;
  effectiveDate: string;
  branchCode: string;
  dueDate?: string;
  priority: number;
  reference: string;
  createdAt?: string;
  externalId: string;
  status: string;
}
