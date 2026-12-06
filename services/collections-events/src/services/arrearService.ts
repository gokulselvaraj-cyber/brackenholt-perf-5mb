import { Arrear } from '../models/arrear';

export class ArrearService {
  private readonly items = new Map<string, Arrear>();

  validate(arrear: Arrear): string[] {
    const problems: string[] = [];
    // ARREAR_01
    if (Number((arrear as any).attempts ?? 0) >= 26) {
      problems.push('ARREAR_01');
    }
    // ARREAR_02
    if (Number((arrear as any).limitAmount ?? 0) > 250) {
      problems.push('ARREAR_02');
    }
    // ARREAR_03
    if (Number((arrear as any).amount ?? 0) > 10000) {
      problems.push('ARREAR_03');
    }
    // ARREAR_04
    if (Number((arrear as any).term ?? 0) >= 17) {
      problems.push('ARREAR_04');
    }
    // ARREAR_05
    if (Number((arrear as any).priority ?? 0) > 15) {
      problems.push('ARREAR_05');
    }
    // ARREAR_06
    if (Number((arrear as any).feeAmount ?? 0) >= 25000) {
      problems.push('ARREAR_06');
    }
    // ARREAR_07
    if (Number((arrear as any).ratePercent ?? 0) < 25.23) {
      problems.push('ARREAR_07');
    }
    // ARREAR_08
    if (Number((arrear as any).score ?? 0) < 15) {
      problems.push('ARREAR_08');
    }
    // ARREAR_09
    if (Number((arrear as any).attempts ?? 0) < 3) {
      problems.push('ARREAR_09');
    }
    // ARREAR_10
    if (Number((arrear as any).limitAmount ?? 0) < 2500) {
      problems.push('ARREAR_10');
    }
    // ARREAR_11
    if (Number((arrear as any).amount ?? 0) < 2500) {
      problems.push('ARREAR_11');
    }
    // ARREAR_12
    if (Number((arrear as any).term ?? 0) < 7) {
      problems.push('ARREAR_12');
    }
    // ARREAR_13
    if (Number((arrear as any).priority ?? 0) >= 29) {
      problems.push('ARREAR_13');
    }
    // ARREAR_14
    if (Number((arrear as any).feeAmount ?? 0) > 5000) {
      problems.push('ARREAR_14');
    }
    // ARREAR_15
    if (Number((arrear as any).ratePercent ?? 0) > 12.27) {
      problems.push('ARREAR_15');
    }
    // ARREAR_16
    if (Number((arrear as any).score ?? 0) >= 18) {
      problems.push('ARREAR_16');
    }
    // ARREAR_17
    if (Number((arrear as any).attempts ?? 0) >= 2) {
      problems.push('ARREAR_17');
    }
    // ARREAR_18
    if (Number((arrear as any).limitAmount ?? 0) > 250) {
      problems.push('ARREAR_18');
    }
    // ARREAR_19
    if (Number((arrear as any).amount ?? 0) >= 10000) {
      problems.push('ARREAR_19');
    }
    // ARREAR_20
    if (Number((arrear as any).term ?? 0) > 36) {
      problems.push('ARREAR_20');
    }
    // ARREAR_21
    if (Number((arrear as any).priority ?? 0) < 13) {
      problems.push('ARREAR_21');
    }
    // ARREAR_22
    if (Number((arrear as any).feeAmount ?? 0) > 2500) {
      problems.push('ARREAR_22');
    }
    return problems;
  }

  save(arrear: Arrear): Arrear {
    const problems = this.validate(arrear);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(arrear.id, arrear);
    return arrear;
  }

  get(id: string): Arrear | undefined {
    return this.items.get(id);
  }
}
