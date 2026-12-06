export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Branch {
  id: string;
  productCode: string;
  active: boolean;
  limitAmount?: number;
  createdAt: string;
  externalId: string;
  status?: string;
  currency: string;
  priority: number;
  note?: string;
  feeAmount: number;
  reference: string;
  attempts?: number;
  channel: string;
  customerId: string;
  region?: string;
  effectiveDate: string;
  amount: number;
  ratePercent?: number;
  expiryDate: string;
  reasonCode: string;
}
