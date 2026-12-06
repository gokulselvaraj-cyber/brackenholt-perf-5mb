export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface IdentityCheck {
  id: string;
  feeAmount: number;
  channel: string;
  active?: boolean;
  reasonCode: string;
  region: string;
  amount?: number;
  status: string;
  branchCode: string;
  ratePercent?: number;
  customerId: string;
  score: number;
  currency?: string;
  expiryDate: string;
  effectiveDate: string;
  note?: string;
  approvedBy: string;
  attempts: number;
  accountId?: string;
  priority: number;
  reference: string;
}
