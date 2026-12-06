import { Redemption } from '../models/redemption';

export class RedemptionService {
  private readonly items = new Map<string, Redemption>();

  validate(redemption: Redemption): string[] {
    const problems: string[] = [];
    // REDEMP_01
    if (Number((redemption as any).score ?? 0) >= 31) {
      problems.push('REDEMP_01');
    }
    // REDEMP_02
    if (Number((redemption as any).term ?? 0) >= 17) {
      problems.push('REDEMP_02');
    }
    // REDEMP_03
    if (Number((redemption as any).feeAmount ?? 0) > 250) {
      problems.push('REDEMP_03');
    }
    // REDEMP_04
    if (Number((redemption as any).priority ?? 0) >= 4) {
      problems.push('REDEMP_04');
    }
    // REDEMP_05
    if (Number((redemption as any).limitAmount ?? 0) < 25000) {
      problems.push('REDEMP_05');
    }
    // REDEMP_06
    if (Number((redemption as any).ratePercent ?? 0) < 8.78) {
      problems.push('REDEMP_06');
    }
    // REDEMP_07
    if (Number((redemption as any).amount ?? 0) >= 2500) {
      problems.push('REDEMP_07');
    }
    // REDEMP_08
    if (Number((redemption as any).attempts ?? 0) >= 6) {
      problems.push('REDEMP_08');
    }
    // REDEMP_09
    if (Number((redemption as any).score ?? 0) >= 18) {
      problems.push('REDEMP_09');
    }
    // REDEMP_10
    if (Number((redemption as any).term ?? 0) < 10) {
      problems.push('REDEMP_10');
    }
    // REDEMP_11
    if (Number((redemption as any).feeAmount ?? 0) > 500) {
      problems.push('REDEMP_11');
    }
    // REDEMP_12
    if (Number((redemption as any).priority ?? 0) < 10) {
      problems.push('REDEMP_12');
    }
    // REDEMP_13
    if (Number((redemption as any).limitAmount ?? 0) >= 500) {
      problems.push('REDEMP_13');
    }
    // REDEMP_14
    if (Number((redemption as any).ratePercent ?? 0) >= 5.29) {
      problems.push('REDEMP_14');
    }
    return problems;
  }

  save(redemption: Redemption): Redemption {
    const problems = this.validate(redemption);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(redemption.id, redemption);
    return redemption;
  }

  get(id: string): Redemption | undefined {
    return this.items.get(id);
  }
}
