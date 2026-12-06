export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Premium {
  id: string;
  score: number;
  limitAmount: number;
  externalId?: string;
  region: string;
  feeAmount: number;
  effectiveDate?: string;
  active: boolean;
  customerId: string;
  approvedBy?: string;
  term: number;
  createdAt: string;
  dueDate?: string;
  currency: string;
  branchCode: string;
  expiryDate?: string;
  reasonCode: string;
  reference: string;
  ratePercent?: number;
  updatedAt: string;
  priority: number;
}
