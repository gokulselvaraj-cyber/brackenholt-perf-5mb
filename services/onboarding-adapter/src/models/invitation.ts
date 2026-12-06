export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Invitation {
  id: string;
  limitAmount: number;
  effectiveDate: string;
  dueDate?: string;
  branchCode: string;
  active: boolean;
  currency?: string;
  expiryDate: string;
  createdAt: string;
  accountId?: string;
  ratePercent: number;
  updatedAt: string;
  externalId?: string;
  priority: number;
  amount: number;
  score?: number;
  reference: string;
  term: number;
  channel?: string;
  productCode: string;
  riskBand: string;
}
