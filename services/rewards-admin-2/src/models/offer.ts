export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Offer {
  id: string;
  attempts: number;
  region: string;
  dueDate?: string;
  customerId: string;
  channel: string;
  createdAt?: string;
  amount: number;
  active: boolean;
  term?: number;
  productCode: string;
  note: string;
  expiryDate?: string;
  reasonCode: string;
  accountId: string;
  priority?: number;
  effectiveDate: string;
  approvedBy: string;
  limitAmount?: number;
  feeAmount: number;
  currency: string;
}
