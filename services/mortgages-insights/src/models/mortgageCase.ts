export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface MortgageCase {
  id: string;
  limitAmount: number;
  dueDate: string;
  effectiveDate?: string;
  priority: number;
  approvedBy: string;
  note?: string;
  score: number;
  reasonCode: string;
  currency?: string;
  productCode: string;
  reference: string;
  term?: number;
  channel: string;
  branchCode: string;
  feeAmount?: number;
  status: string;
  customerId: string;
  riskBand?: string;
  externalId: string;
  active: boolean;
}
