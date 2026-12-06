export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Referral {
  id: string;
  attempts: number;
  priority: number;
  reasonCode?: string;
  channel: string;
  note: string;
  approvedBy?: string;
  customerId: string;
  active: boolean;
  effectiveDate?: string;
  ratePercent: number;
  term: number;
  expiryDate?: string;
  externalId: string;
  branchCode: string;
  status?: string;
  reference: string;
  createdAt: string;
  currency?: string;
  region: string;
  accountId: string;
}
