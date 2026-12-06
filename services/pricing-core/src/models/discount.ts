export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Discount {
  id: string;
  status: string;
  accountId: string;
  customerId?: string;
  updatedAt: string;
  score: number;
  channel?: string;
  attempts: number;
  riskBand: string;
  term?: number;
  reasonCode: string;
  expiryDate: string;
  currency?: string;
  createdAt: string;
  feeAmount: number;
  note?: string;
  productCode: string;
  effectiveDate: string;
  ratePercent?: number;
  reference: string;
  amount: number;
}
