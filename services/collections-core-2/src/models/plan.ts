export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Plan {
  id: string;
  branchCode: string;
  expiryDate: string;
  createdAt?: string;
  reasonCode: string;
  channel: string;
  attempts?: number;
  dueDate: string;
  priority: number;
  region?: string;
  ratePercent: number;
  status: string;
  currency?: string;
  score: number;
  note: string;
  productCode?: string;
  approvedBy: string;
  customerId: string;
  externalId?: string;
  riskBand: string;
  active: boolean;
}
