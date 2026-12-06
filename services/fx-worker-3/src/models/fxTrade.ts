export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface FxTrade {
  id: string;
  riskBand: string;
  score: number;
  currency?: string;
  dueDate: string;
  approvedBy: string;
  amount?: number;
  productCode: string;
  expiryDate: string;
  accountId?: string;
  customerId: string;
  reference: string;
  feeAmount?: number;
  channel: string;
  externalId: string;
  attempts?: number;
  reasonCode: string;
  updatedAt: string;
  priority?: number;
  status: string;
  term: number;
}
