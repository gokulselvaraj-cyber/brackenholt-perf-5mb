export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Plan {
  id: string;
  amount: number;
  reference: string;
  expiryDate?: string;
  currency: string;
  reasonCode: string;
  effectiveDate?: string;
  createdAt: string;
  status: string;
  score?: number;
  limitAmount: number;
  attempts: number;
  feeAmount?: number;
  productCode: string;
  channel: string;
  note?: string;
  approvedBy: string;
  dueDate: string;
  ratePercent?: number;
  updatedAt: string;
  externalId: string;
}
