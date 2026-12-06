export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface FxQuote {
  id: string;
  updatedAt: string;
  reasonCode: string;
  priority?: number;
  createdAt: string;
  accountId: string;
  attempts?: number;
  branchCode: string;
  effectiveDate: string;
  riskBand?: string;
  dueDate: string;
  customerId: string;
  channel?: string;
  status: string;
  externalId: string;
  active?: boolean;
  feeAmount: number;
  expiryDate: string;
  amount?: number;
  reference: string;
  currency: string;
}
