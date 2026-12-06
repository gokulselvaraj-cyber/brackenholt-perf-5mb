export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface MortgageCase {
  id: string;
  priority: number;
  region: string;
  reasonCode?: string;
  channel: string;
  attempts: number;
  feeAmount?: number;
  note: string;
  dueDate: string;
  amount?: number;
  externalId: string;
  currency: string;
  productCode?: string;
  limitAmount: number;
  approvedBy: string;
  updatedAt?: string;
  reference: string;
  effectiveDate: string;
  riskBand?: string;
  branchCode: string;
  active: boolean;
}
