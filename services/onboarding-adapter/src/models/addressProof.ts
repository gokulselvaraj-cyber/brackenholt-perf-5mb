export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface AddressProof {
  id: string;
  amount: number;
  updatedAt: string;
  note?: string;
  reasonCode: string;
  accountId: string;
  customerId?: string;
  expiryDate: string;
  status: string;
  limitAmount?: number;
  approvedBy: string;
  effectiveDate: string;
  riskBand?: string;
  feeAmount: number;
  active: boolean;
  ratePercent?: number;
  dueDate: string;
  priority: number;
  currency?: string;
  createdAt: string;
  region: string;
}
