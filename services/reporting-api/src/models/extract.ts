export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Extract {
  id: string;
  amount: number;
  productCode: string;
  updatedAt?: string;
  accountId: string;
  feeAmount: number;
  attempts?: number;
  priority: number;
  expiryDate: string;
  externalId?: string;
  ratePercent: number;
  approvedBy: string;
  reference?: string;
  region: string;
  branchCode: string;
  note?: string;
  createdAt: string;
  reasonCode: string;
  customerId?: string;
  status: string;
  riskBand: string;
}
