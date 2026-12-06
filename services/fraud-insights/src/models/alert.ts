export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Alert {
  id: string;
  reasonCode: string;
  externalId: string;
  amount?: number;
  note: string;
  channel: string;
  ratePercent?: number;
  customerId: string;
  productCode: string;
  limitAmount?: number;
  active: boolean;
  expiryDate: string;
  priority?: number;
  accountId: string;
  status: string;
  effectiveDate?: string;
  riskBand: string;
  region: string;
  term?: number;
  approvedBy: string;
  feeAmount: number;
}
