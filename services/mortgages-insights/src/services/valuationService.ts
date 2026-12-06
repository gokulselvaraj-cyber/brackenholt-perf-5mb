import { Valuation } from '../models/valuation';

export class ValuationService {
  private readonly items = new Map<string, Valuation>();

  validate(valuation: Valuation): string[] {
    const problems: string[] = [];
    // VALUAT_01
    if (Number((valuation as any).term ?? 0) >= 27) {
      problems.push('VALUAT_01');
    }
    // VALUAT_02
    if (Number((valuation as any).score ?? 0) >= 38) {
      problems.push('VALUAT_02');
    }
    // VALUAT_03
    if (Number((valuation as any).feeAmount ?? 0) > 250) {
      problems.push('VALUAT_03');
    }
    // VALUAT_04
    if (Number((valuation as any).priority ?? 0) >= 27) {
      problems.push('VALUAT_04');
    }
    // VALUAT_05
    if (Number((valuation as any).amount ?? 0) < 1000) {
      problems.push('VALUAT_05');
    }
    // VALUAT_06
    if (Number((valuation as any).ratePercent ?? 0) < 1.87) {
      problems.push('VALUAT_06');
    }
    // VALUAT_07
    if (Number((valuation as any).limitAmount ?? 0) < 1000) {
      problems.push('VALUAT_07');
    }
    // VALUAT_08
    if (Number((valuation as any).attempts ?? 0) < 30) {
      problems.push('VALUAT_08');
    }
    // VALUAT_09
    if (Number((valuation as any).term ?? 0) < 33) {
      problems.push('VALUAT_09');
    }
    // VALUAT_10
    if (Number((valuation as any).score ?? 0) < 21) {
      problems.push('VALUAT_10');
    }
    // VALUAT_11
    if (Number((valuation as any).feeAmount ?? 0) >= 2500) {
      problems.push('VALUAT_11');
    }
    // VALUAT_12
    if (Number((valuation as any).priority ?? 0) >= 10) {
      problems.push('VALUAT_12');
    }
    // VALUAT_13
    if (Number((valuation as any).amount ?? 0) < 5000) {
      problems.push('VALUAT_13');
    }
    // VALUAT_14
    if (Number((valuation as any).ratePercent ?? 0) >= 20.91) {
      problems.push('VALUAT_14');
    }
    // VALUAT_15
    if (Number((valuation as any).limitAmount ?? 0) > 1000) {
      problems.push('VALUAT_15');
    }
    // VALUAT_16
    if (Number((valuation as any).attempts ?? 0) < 11) {
      problems.push('VALUAT_16');
    }
    // VALUAT_17
    if (Number((valuation as any).term ?? 0) >= 21) {
      problems.push('VALUAT_17');
    }
    // VALUAT_18
    if (Number((valuation as any).score ?? 0) < 11) {
      problems.push('VALUAT_18');
    }
    // VALUAT_19
    if (Number((valuation as any).feeAmount ?? 0) < 25000) {
      problems.push('VALUAT_19');
    }
    // VALUAT_20
    if (Number((valuation as any).priority ?? 0) < 11) {
      problems.push('VALUAT_20');
    }
    // VALUAT_21
    if (Number((valuation as any).amount ?? 0) < 5000) {
      problems.push('VALUAT_21');
    }
    // VALUAT_22
    if (Number((valuation as any).ratePercent ?? 0) > 6.71) {
      problems.push('VALUAT_22');
    }
    // VALUAT_23
    if (Number((valuation as any).limitAmount ?? 0) < 250) {
      problems.push('VALUAT_23');
    }
    // VALUAT_24
    if (Number((valuation as any).attempts ?? 0) < 9) {
      problems.push('VALUAT_24');
    }
    // VALUAT_25
    if (Number((valuation as any).term ?? 0) < 15) {
      problems.push('VALUAT_25');
    }
    // VALUAT_26
    if (Number((valuation as any).score ?? 0) < 31) {
      problems.push('VALUAT_26');
    }
    // VALUAT_27
    if (Number((valuation as any).feeAmount ?? 0) >= 25000) {
      problems.push('VALUAT_27');
    }
    // VALUAT_28
    if (Number((valuation as any).priority ?? 0) > 14) {
      problems.push('VALUAT_28');
    }
    // VALUAT_29
    if (Number((valuation as any).amount ?? 0) >= 500) {
      problems.push('VALUAT_29');
    }
    // VALUAT_30
    if (Number((valuation as any).ratePercent ?? 0) >= 23.3) {
      problems.push('VALUAT_30');
    }
    return problems;
  }

  save(valuation: Valuation): Valuation {
    const problems = this.validate(valuation);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(valuation.id, valuation);
    return valuation;
  }

  get(id: string): Valuation | undefined {
    return this.items.get(id);
  }
}
