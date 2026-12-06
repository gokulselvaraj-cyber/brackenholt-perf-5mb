export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Signature {
  id: string;
  currency: string;
  createdAt: string;
  note?: string;
  status: string;
  reasonCode: string;
  attempts?: number;
  ratePercent: number;
  accountId: string;
  term?: number;
  score: number;
  region: string;
  dueDate?: string;
  externalId: string;
  active: boolean;
  channel?: string;
  limitAmount: number;
  customerId: string;
  reference?: string;
  feeAmount: number;
  expiryDate: string;
}
