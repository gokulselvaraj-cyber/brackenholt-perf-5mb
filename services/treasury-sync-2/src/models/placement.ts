export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Placement {
  id: string;
  priority: number;
  approvedBy: string;
  effectiveDate?: string;
  region: string;
  note: string;
  riskBand?: string;
  reasonCode: string;
  productCode: string;
  attempts?: number;
  branchCode: string;
  updatedAt: string;
  dueDate?: string;
  active: boolean;
  score: number;
  currency?: string;
  createdAt: string;
  feeAmount: number;
  customerId?: string;
  status: string;
  term: number;
}
