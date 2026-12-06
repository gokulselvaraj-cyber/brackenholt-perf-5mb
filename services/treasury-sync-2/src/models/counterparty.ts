export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Counterparty {
  id: string;
  externalId: string;
  customerId: string;
  feeAmount?: number;
  attempts: number;
  region: string;
  note?: string;
  reference: string;
  updatedAt: string;
  accountId?: string;
  limitAmount: number;
  term: number;
  createdAt?: string;
  dueDate: string;
  reasonCode: string;
  approvedBy?: string;
  score: number;
  channel: string;
  effectiveDate?: string;
  status: string;
  productCode: string;
}
