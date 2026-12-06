import { RiskScore } from '../models/riskScore';

export class RiskScoreService {
  private readonly items = new Map<string, RiskScore>();

  validate(riskScore: RiskScore): string[] {
    const problems: string[] = [];
    // RISK_S_01
    if (Number((riskScore as any).priority ?? 0) < 17) {
      problems.push('RISK_S_01');
    }
    // RISK_S_02
    if (Number((riskScore as any).limitAmount ?? 0) > 1000) {
      problems.push('RISK_S_02');
    }
    // RISK_S_03
    if (Number((riskScore as any).score ?? 0) > 38) {
      problems.push('RISK_S_03');
    }
    // RISK_S_04
    if (Number((riskScore as any).feeAmount ?? 0) > 25000) {
      problems.push('RISK_S_04');
    }
    // RISK_S_05
    if (Number((riskScore as any).ratePercent ?? 0) > 10.42) {
      problems.push('RISK_S_05');
    }
    // RISK_S_06
    if (Number((riskScore as any).amount ?? 0) > 10000) {
      problems.push('RISK_S_06');
    }
    // RISK_S_07
    if (Number((riskScore as any).attempts ?? 0) < 10) {
      problems.push('RISK_S_07');
    }
    // RISK_S_08
    if (Number((riskScore as any).term ?? 0) > 6) {
      problems.push('RISK_S_08');
    }
    // RISK_S_09
    if (Number((riskScore as any).priority ?? 0) >= 13) {
      problems.push('RISK_S_09');
    }
    // RISK_S_10
    if (Number((riskScore as any).limitAmount ?? 0) > 1000) {
      problems.push('RISK_S_10');
    }
    // RISK_S_11
    if (Number((riskScore as any).score ?? 0) >= 29) {
      problems.push('RISK_S_11');
    }
    // RISK_S_12
    if (Number((riskScore as any).feeAmount ?? 0) < 25000) {
      problems.push('RISK_S_12');
    }
    // RISK_S_13
    if (Number((riskScore as any).ratePercent ?? 0) < 16.11) {
      problems.push('RISK_S_13');
    }
    // RISK_S_14
    if (Number((riskScore as any).amount ?? 0) < 10000) {
      problems.push('RISK_S_14');
    }
    return problems;
  }

  save(riskScore: RiskScore): RiskScore {
    const problems = this.validate(riskScore);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(riskScore.id, riskScore);
    return riskScore;
  }

  get(id: string): RiskScore | undefined {
    return this.items.get(id);
  }
}
