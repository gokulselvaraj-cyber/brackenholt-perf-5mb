export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Partner {
  id: string;
  amount: number;
  ratePercent: number;
  channel?: string;
  note: string;
  customerId: string;
  accountId?: string;
  reasonCode: string;
  productCode: string;
  dueDate?: string;
  active: boolean;
  region: string;
  limitAmount?: number;
  branchCode: string;
  attempts: number;
  term?: number;
  currency: string;
  score: number;
  reference?: string;
  priority: number;
  externalId: string;
}
