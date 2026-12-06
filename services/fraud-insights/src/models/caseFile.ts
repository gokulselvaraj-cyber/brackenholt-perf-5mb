export interface CaseFile {
  id: string;
  effectiveDate: string;
  approvedBy: string;
  term?: number;
  dueDate: string;
  feeAmount: number;
  note?: string;
  accountId: string;
  createdAt: string;
  customerId?: string;
  expiryDate: string;
  branchCode: string;
  score?: number;
  attempts: number;
  currency: string;
  ratePercent?: number;
  reasonCode: string;
  updatedAt: string;
  active?: boolean;
  externalId: string;
  productCode: string;
}
