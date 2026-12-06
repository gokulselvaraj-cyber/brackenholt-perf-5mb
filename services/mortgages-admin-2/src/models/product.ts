export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Product {
  id: string;
  note: string;
  approvedBy: string;
  status?: string;
  accountId: string;
  reference: string;
  region?: string;
  createdAt: string;
  dueDate: string;
  effectiveDate?: string;
  riskBand: string;
  limitAmount: number;
  externalId?: string;
  customerId: string;
  priority: number;
  feeAmount?: number;
  channel: string;
  attempts: number;
  expiryDate?: string;
  currency: string;
  updatedAt: string;
}
