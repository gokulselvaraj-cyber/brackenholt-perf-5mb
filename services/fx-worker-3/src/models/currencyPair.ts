export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface CurrencyPair {
  id: string;
  note: string;
  priority: number;
  reference?: string;
  effectiveDate: string;
  productCode: string;
  riskBand?: string;
  reasonCode: string;
  ratePercent: number;
  channel?: string;
  attempts: number;
  updatedAt: string;
  amount?: number;
  accountId: string;
  dueDate: string;
  createdAt?: string;
  customerId: string;
  approvedBy: string;
  branchCode?: string;
  term: number;
  score: number;
}
