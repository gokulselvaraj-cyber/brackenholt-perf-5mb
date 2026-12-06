export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Redemption {
  id: string;
  expiryDate: string;
  dueDate: string;
  note?: string;
  accountId: string;
  effectiveDate: string;
  limitAmount?: number;
  feeAmount: number;
  reference: string;
  channel?: string;
  productCode: string;
  attempts: number;
  ratePercent?: number;
  status: string;
  createdAt: string;
  term?: number;
  updatedAt: string;
  priority: number;
  reasonCode?: string;
  customerId: string;
  branchCode: string;
}
