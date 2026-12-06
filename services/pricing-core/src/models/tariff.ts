export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Tariff {
  id: string;
  status: string;
  note: string;
  limitAmount?: number;
  createdAt: string;
  customerId: string;
  score?: number;
  amount: number;
  priority: number;
  reference?: string;
  channel: string;
  attempts: number;
  effectiveDate?: string;
  approvedBy: string;
  reasonCode: string;
  updatedAt?: string;
  ratePercent: number;
  currency: string;
  expiryDate?: string;
  active: boolean;
  term: number;
}
