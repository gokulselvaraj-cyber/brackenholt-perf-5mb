export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Arrear {
  id: string;
  channel: string;
  expiryDate: string;
  dueDate?: string;
  externalId: string;
  reasonCode: string;
  productCode?: string;
  limitAmount: number;
  branchCode: string;
  attempts?: number;
  approvedBy: string;
  createdAt: string;
  priority?: number;
  amount: number;
  active: boolean;
  currency?: string;
  status: string;
  reference: string;
  score?: number;
  note: string;
  riskBand: string;
}
