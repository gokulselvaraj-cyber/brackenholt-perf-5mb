export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Applicant {
  id: string;
  amount: number;
  active: boolean;
  channel?: string;
  approvedBy: string;
  dueDate: string;
  customerId?: string;
  reasonCode: string;
  currency: string;
  riskBand?: string;
  effectiveDate: string;
  score: number;
  feeAmount?: number;
  expiryDate: string;
  note: string;
  externalId?: string;
  accountId: string;
  priority: number;
  region?: string;
  updatedAt: string;
  limitAmount: number;
}
