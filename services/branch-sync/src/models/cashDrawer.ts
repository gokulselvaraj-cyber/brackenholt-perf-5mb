export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface CashDrawer {
  id: string;
  branchCode: string;
  active: boolean;
  expiryDate?: string;
  reasonCode: string;
  updatedAt: string;
  approvedBy?: string;
  term: number;
  dueDate: string;
  region?: string;
  ratePercent: number;
  productCode: string;
  feeAmount?: number;
  note: string;
  score: number;
  attempts?: number;
  priority: number;
  createdAt: string;
  status?: string;
  amount: number;
  currency: string;
}
