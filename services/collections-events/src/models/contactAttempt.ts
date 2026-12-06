export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface ContactAttempt {
  id: string;
  term: number;
  priority: number;
  attempts?: number;
  productCode: string;
  limitAmount: number;
  updatedAt?: string;
  active: boolean;
  status: string;
  dueDate?: string;
  reasonCode: string;
  score: number;
  amount?: number;
  effectiveDate: string;
  feeAmount: number;
  ratePercent?: number;
  expiryDate: string;
  externalId: string;
  channel?: string;
  note: string;
  createdAt: string;
}
