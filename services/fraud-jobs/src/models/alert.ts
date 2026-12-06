export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Alert {
  id: string;
  priority: number;
  region: string;
  approvedBy?: string;
  effectiveDate: string;
  note: string;
  amount?: number;
  score: number;
  riskBand: string;
  dueDate?: string;
  feeAmount: number;
  externalId: string;
  customerId?: string;
  updatedAt: string;
  branchCode: string;
  active?: boolean;
  reasonCode: string;
  attempts: number;
  status?: string;
  expiryDate: string;
  productCode: string;
}
