export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Extract {
  id: string;
  feeAmount: number;
  externalId: string;
  productCode?: string;
  limitAmount: number;
  updatedAt: string;
  priority?: number;
  branchCode: string;
  approvedBy: string;
  dueDate?: string;
  amount: number;
  riskBand: string;
  score?: number;
  region: string;
  expiryDate: string;
  active?: boolean;
  accountId: string;
  currency: string;
  status?: string;
  term: number;
  effectiveDate: string;
}
