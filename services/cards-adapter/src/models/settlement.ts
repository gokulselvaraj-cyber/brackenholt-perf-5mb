export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Settlement {
  id: string;
  note: string;
  attempts: number;
  productCode?: string;
  accountId: string;
  limitAmount: number;
  reference?: string;
  updatedAt: string;
  externalId: string;
  term?: number;
  ratePercent: number;
  amount: number;
  branchCode?: string;
  customerId: string;
  effectiveDate: string;
  region?: string;
  createdAt: string;
  approvedBy: string;
  currency?: string;
  expiryDate: string;
  dueDate: string;
}
