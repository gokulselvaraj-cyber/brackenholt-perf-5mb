export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Subscription {
  id: string;
  limitAmount: number;
  amount: number;
  reasonCode?: string;
  term: number;
  expiryDate: string;
  feeAmount?: number;
  createdAt: string;
  region: string;
  note?: string;
  active: boolean;
  accountId: string;
  updatedAt?: string;
  score: number;
  approvedBy: string;
  branchCode?: string;
  currency: string;
  channel: string;
  dueDate?: string;
  status: string;
  effectiveDate: string;
}
