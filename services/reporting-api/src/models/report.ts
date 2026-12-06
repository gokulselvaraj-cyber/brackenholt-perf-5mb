export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Report {
  id: string;
  active: boolean;
  ratePercent: number;
  approvedBy?: string;
  status: string;
  riskBand: string;
  term?: number;
  expiryDate: string;
  productCode: string;
  feeAmount?: number;
  customerId: string;
  priority: number;
  region?: string;
  externalId: string;
  createdAt: string;
  reference?: string;
  limitAmount: number;
  dueDate: string;
  branchCode?: string;
  attempts: number;
  note: string;
}
