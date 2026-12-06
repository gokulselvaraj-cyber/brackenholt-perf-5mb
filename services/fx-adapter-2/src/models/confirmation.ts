export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Confirmation {
  id: string;
  dueDate: string;
  limitAmount: number;
  reference?: string;
  createdAt: string;
  updatedAt: string;
  productCode?: string;
  active: boolean;
  approvedBy: string;
  region?: string;
  term: number;
  attempts: number;
  externalId?: string;
  effectiveDate: string;
  currency: string;
  branchCode?: string;
  score: number;
  priority: number;
  expiryDate?: string;
  customerId: string;
  accountId: string;
}
