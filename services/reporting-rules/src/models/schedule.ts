export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Schedule {
  id: string;
  productCode: string;
  region: string;
  status?: string;
  ratePercent: number;
  active: boolean;
  term?: number;
  updatedAt: string;
  note: string;
  riskBand?: string;
  effectiveDate: string;
  limitAmount: number;
  channel?: string;
  expiryDate: string;
  customerId: string;
  amount?: number;
  priority: number;
  score: number;
  reference?: string;
  createdAt: string;
  reasonCode: string;
}
