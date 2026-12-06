export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface CashForecast {
  id: string;
  externalId: string;
  effectiveDate: string;
  approvedBy?: string;
  branchCode: string;
  note: string;
  score?: number;
  feeAmount: number;
  priority: number;
  riskBand?: string;
  productCode: string;
  ratePercent: number;
  attempts?: number;
  currency: string;
  channel: string;
  updatedAt?: string;
  customerId: string;
  createdAt: string;
  dueDate?: string;
  expiryDate: string;
  region: string;
}
