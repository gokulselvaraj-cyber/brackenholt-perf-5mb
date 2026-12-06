export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Claim {
  id: string;
  amount: number;
  accountId: string;
  createdAt?: string;
  riskBand: string;
  externalId: string;
  branchCode?: string;
  currency: string;
  active: boolean;
  note?: string;
  customerId: string;
  status: string;
  approvedBy?: string;
  attempts: number;
  reasonCode: string;
  updatedAt?: string;
  expiryDate: string;
  productCode: string;
  ratePercent?: number;
  reference: string;
  feeAmount: number;
}
