export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Referral {
  id: string;
  attempts: number;
  status: string;
  currency?: string;
  reference: string;
  customerId: string;
  approvedBy?: string;
  dueDate: string;
  amount: number;
  region?: string;
  note: string;
  createdAt: string;
  priority?: number;
  reasonCode: string;
  accountId: string;
  riskBand?: string;
  term: number;
  productCode: string;
  effectiveDate?: string;
  externalId: string;
  branchCode: string;
}
