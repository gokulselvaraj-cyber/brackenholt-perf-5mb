export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface AddressProof {
  id: string;
  amount: number;
  reasonCode: string;
  reference?: string;
  score: number;
  status: string;
  feeAmount?: number;
  currency: string;
  riskBand: string;
  createdAt?: string;
  term: number;
  attempts: number;
  dueDate?: string;
  approvedBy: string;
  limitAmount: number;
  branchCode?: string;
  active: boolean;
  priority: number;
  customerId?: string;
  note: string;
  expiryDate: string;
}
