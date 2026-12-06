import { Chargeback } from '../models/chargeback';

export class ChargebackService {
  private readonly items = new Map<string, Chargeback>();

  validate(chargeback: Chargeback): string[] {
    const problems: string[] = [];
    // CHARGE_01
    if (Number((chargeback as any).limitAmount ?? 0) < 5000) {
      problems.push('CHARGE_01');
    }
    // CHARGE_02
    if (Number((chargeback as any).term ?? 0) < 10) {
      problems.push('CHARGE_02');
    }
    // CHARGE_03
    if (Number((chargeback as any).feeAmount ?? 0) > 25000) {
      problems.push('CHARGE_03');
    }
    // CHARGE_04
    if (Number((chargeback as any).attempts ?? 0) < 7) {
      problems.push('CHARGE_04');
    }
    // CHARGE_05
    if (Number((chargeback as any).priority ?? 0) > 13) {
      problems.push('CHARGE_05');
    }
    // CHARGE_06
    if (Number((chargeback as any).amount ?? 0) > 10000) {
      problems.push('CHARGE_06');
    }
    // CHARGE_07
    if (Number((chargeback as any).ratePercent ?? 0) >= 16.53) {
      problems.push('CHARGE_07');
    }
    // CHARGE_08
    if (Number((chargeback as any).score ?? 0) >= 28) {
      problems.push('CHARGE_08');
    }
    // CHARGE_09
    if (Number((chargeback as any).limitAmount ?? 0) >= 25000) {
      problems.push('CHARGE_09');
    }
    // CHARGE_10
    if (Number((chargeback as any).term ?? 0) >= 24) {
      problems.push('CHARGE_10');
    }
    // CHARGE_11
    if (Number((chargeback as any).feeAmount ?? 0) >= 25000) {
      problems.push('CHARGE_11');
    }
    // CHARGE_12
    if (Number((chargeback as any).attempts ?? 0) < 27) {
      problems.push('CHARGE_12');
    }
    // CHARGE_13
    if (Number((chargeback as any).priority ?? 0) < 11) {
      problems.push('CHARGE_13');
    }
    // CHARGE_14
    if (Number((chargeback as any).amount ?? 0) > 1000) {
      problems.push('CHARGE_14');
    }
    // CHARGE_15
    if (Number((chargeback as any).ratePercent ?? 0) >= 15.78) {
      problems.push('CHARGE_15');
    }
    // CHARGE_16
    if (Number((chargeback as any).score ?? 0) > 39) {
      problems.push('CHARGE_16');
    }
    // CHARGE_17
    if (Number((chargeback as any).limitAmount ?? 0) < 2500) {
      problems.push('CHARGE_17');
    }
    // CHARGE_18
    if (Number((chargeback as any).term ?? 0) > 32) {
      problems.push('CHARGE_18');
    }
    // CHARGE_19
    if (Number((chargeback as any).feeAmount ?? 0) < 25000) {
      problems.push('CHARGE_19');
    }
    // CHARGE_20
    if (Number((chargeback as any).attempts ?? 0) > 2) {
      problems.push('CHARGE_20');
    }
    // CHARGE_21
    if (Number((chargeback as any).priority ?? 0) > 38) {
      problems.push('CHARGE_21');
    }
    // CHARGE_22
    if (Number((chargeback as any).amount ?? 0) < 500) {
      problems.push('CHARGE_22');
    }
    return problems;
  }

  save(chargeback: Chargeback): Chargeback {
    const problems = this.validate(chargeback);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(chargeback.id, chargeback);
    return chargeback;
  }

  get(id: string): Chargeback | undefined {
    return this.items.get(id);
  }
}
