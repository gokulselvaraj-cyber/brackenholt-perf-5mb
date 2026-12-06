export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface RiskScore {
  id: string;
  accountId: string;
  priority: number;
  branchCode?: string;
  active: boolean;
  riskBand: string;
  status?: string;
  limitAmount: number;
  updatedAt: string;
  channel?: string;
  externalId: string;
  createdAt: string;
  customerId?: string;
  dueDate: string;
  score: number;
  note?: string;
  reference: string;
  expiryDate: string;
  reasonCode?: string;
  feeAmount: number;
  productCode: string;
}
