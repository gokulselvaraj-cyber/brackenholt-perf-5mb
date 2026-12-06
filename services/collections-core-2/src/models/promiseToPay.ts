export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface PromiseToPay {
  id: string;
  approvedBy: string;
  effectiveDate: string;
  accountId?: string;
  feeAmount: number;
  createdAt: string;
  branchCode?: string;
  riskBand: string;
  amount: number;
  reasonCode?: string;
  priority: number;
  term: number;
  expiryDate?: string;
  currency: string;
  reference: string;
  attempts?: number;
  dueDate: string;
  score: number;
  customerId?: string;
  productCode: string;
  externalId: string;
}
