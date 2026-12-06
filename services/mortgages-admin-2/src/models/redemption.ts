export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Redemption {
  id: string;
  branchCode: string;
  channel: string;
  createdAt?: string;
  effectiveDate: string;
  externalId: string;
  accountId?: string;
  score: number;
  term: number;
  feeAmount?: number;
  priority: number;
  updatedAt: string;
  region?: string;
  reasonCode: string;
  expiryDate: string;
  dueDate?: string;
  currency: string;
  limitAmount: number;
  active?: boolean;
  reference: string;
  status: string;
}
