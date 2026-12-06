export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Tariff {
  id: string;
  expiryDate: string;
  amount: number;
  term?: number;
  score: number;
  feeAmount: number;
  riskBand?: string;
  effectiveDate: string;
  branchCode: string;
  attempts?: number;
  note: string;
  channel: string;
  currency?: string;
  updatedAt: string;
  productCode: string;
  externalId?: string;
  priority: number;
  customerId: string;
  ratePercent?: number;
  createdAt: string;
  limitAmount: number;
}
