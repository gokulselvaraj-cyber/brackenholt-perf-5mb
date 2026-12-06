export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Bundle {
  id: string;
  accountId: string;
  riskBand: string;
  term?: number;
  updatedAt: string;
  reasonCode: string;
  note?: string;
  active: boolean;
  limitAmount: number;
  productCode?: string;
  externalId: string;
  approvedBy: string;
  expiryDate?: string;
  score: number;
  currency: string;
  region?: string;
  branchCode: string;
  feeAmount: number;
  amount?: number;
  createdAt: string;
  reference: string;
}
