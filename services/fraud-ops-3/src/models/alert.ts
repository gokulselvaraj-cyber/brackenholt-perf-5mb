export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Alert {
  id: string;
  attempts: number;
  reference: string;
  branchCode?: string;
  score: number;
  updatedAt: string;
  priority?: number;
  feeAmount: number;
  dueDate: string;
  channel?: string;
  note: string;
  productCode: string;
  riskBand?: string;
  active: boolean;
  createdAt: string;
  effectiveDate?: string;
  customerId: string;
  approvedBy: string;
  ratePercent?: number;
  limitAmount: number;
  region: string;
}
