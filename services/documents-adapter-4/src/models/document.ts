export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Document {
  id: string;
  term: number;
  channel: string;
  active?: boolean;
  status: string;
  riskBand: string;
  note?: string;
  expiryDate: string;
  createdAt: string;
  attempts?: number;
  reasonCode: string;
  region: string;
  branchCode?: string;
  feeAmount: number;
  currency: string;
  productCode?: string;
  effectiveDate: string;
  dueDate: string;
  score?: number;
  priority: number;
  updatedAt: string;
}
