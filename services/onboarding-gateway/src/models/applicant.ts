export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Applicant {
  id: string;
  region: string;
  riskBand: string;
  amount?: number;
  effectiveDate: string;
  reference: string;
  accountId?: string;
  priority: number;
  currency: string;
  ratePercent?: number;
  score: number;
  feeAmount: number;
  reasonCode?: string;
  productCode: string;
  channel: string;
  term?: number;
  updatedAt: string;
  status: string;
  attempts?: number;
  approvedBy: string;
  customerId: string;
}
