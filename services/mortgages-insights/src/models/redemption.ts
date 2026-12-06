export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Redemption {
  id: string;
  feeAmount: number;
  reference: string;
  note?: string;
  accountId: string;
  expiryDate: string;
  createdAt?: string;
  attempts: number;
  status: string;
  channel?: string;
  effectiveDate: string;
  branchCode: string;
  priority?: number;
  currency: string;
  approvedBy: string;
  score?: number;
  term: number;
  limitAmount: number;
  amount?: number;
  region: string;
  customerId: string;
}
