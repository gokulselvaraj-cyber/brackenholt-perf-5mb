export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Netting {
  id: string;
  channel: string;
  updatedAt: string;
  accountId?: string;
  approvedBy: string;
  createdAt: string;
  attempts?: number;
  feeAmount: number;
  ratePercent: number;
  note?: string;
  region: string;
  productCode: string;
  customerId?: string;
  active: boolean;
  externalId: string;
  branchCode?: string;
  priority: number;
  limitAmount: number;
  score?: number;
  status: string;
  expiryDate: string;
}
