export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface CurrencyPair {
  id: string;
  active: boolean;
  customerId: string;
  externalId?: string;
  channel: string;
  score: number;
  approvedBy?: string;
  createdAt: string;
  reasonCode: string;
  currency?: string;
  amount: number;
  accountId: string;
  feeAmount?: number;
  note: string;
  limitAmount: number;
  region?: string;
  effectiveDate: string;
  dueDate: string;
  productCode?: string;
  attempts: number;
  branchCode: string;
}
