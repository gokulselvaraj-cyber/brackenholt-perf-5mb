export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Discount {
  id: string;
  customerId: string;
  note: string;
  expiryDate?: string;
  region: string;
  branchCode: string;
  productCode?: string;
  attempts: number;
  riskBand: string;
  dueDate?: string;
  feeAmount: number;
  limitAmount: number;
  createdAt?: string;
  term: number;
  effectiveDate: string;
  priority?: number;
  active: boolean;
  channel: string;
  currency?: string;
  reference: string;
  ratePercent: number;
}
