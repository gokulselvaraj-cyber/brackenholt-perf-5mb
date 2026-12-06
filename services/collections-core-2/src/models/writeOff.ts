export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface WriteOff {
  id: string;
  externalId: string;
  ratePercent: number;
  term?: number;
  priority: number;
  branchCode: string;
  amount?: number;
  reference: string;
  attempts: number;
  region?: string;
  productCode: string;
  customerId: string;
  dueDate?: string;
  feeAmount: number;
  channel: string;
  updatedAt?: string;
  active: boolean;
  note: string;
  expiryDate?: string;
  currency: string;
  approvedBy: string;
}
