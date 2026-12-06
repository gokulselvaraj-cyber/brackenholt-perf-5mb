export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface ContactAttempt {
  id: string;
  region: string;
  effectiveDate: string;
  accountId?: string;
  expiryDate: string;
  externalId: string;
  priority?: number;
  approvedBy: string;
  ratePercent: number;
  limitAmount?: number;
  feeAmount: number;
  amount: number;
  reasonCode?: string;
  reference: string;
  riskBand: string;
  status?: string;
  productCode: string;
  branchCode: string;
  customerId?: string;
  currency: string;
  term: number;
}
