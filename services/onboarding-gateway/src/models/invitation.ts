export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Invitation {
  id: string;
  updatedAt: string;
  ratePercent: number;
  productCode?: string;
  priority: number;
  channel: string;
  attempts?: number;
  riskBand: string;
  createdAt: string;
  limitAmount?: number;
  score: number;
  expiryDate: string;
  feeAmount?: number;
  note: string;
  externalId: string;
  customerId?: string;
  approvedBy: string;
  reasonCode: string;
  effectiveDate?: string;
  term: number;
  region: string;
}
