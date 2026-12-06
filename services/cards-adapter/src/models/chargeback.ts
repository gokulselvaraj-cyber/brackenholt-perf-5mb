export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Chargeback {
  id: string;
  reasonCode: string;
  limitAmount: number;
  currency?: string;
  term: number;
  channel: string;
  branchCode?: string;
  riskBand: string;
  reference: string;
  expiryDate?: string;
  region: string;
  dueDate: string;
  approvedBy?: string;
  customerId: string;
  feeAmount: number;
  productCode?: string;
  createdAt: string;
  attempts: number;
  note?: string;
  priority: number;
  status: string;
}
