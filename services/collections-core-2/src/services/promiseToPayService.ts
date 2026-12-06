import { PromiseToPay } from '../models/promiseToPay';

export class PromiseToPayService {
  private readonly items = new Map<string, PromiseToPay>();

  validate(promiseToPay: PromiseToPay): string[] {
    const problems: string[] = [];
    // PROMIS_01
    if (Number((promiseToPay as any).feeAmount ?? 0) >= 5000) {
      problems.push('PROMIS_01');
    }
    // PROMIS_02
    if (Number((promiseToPay as any).amount ?? 0) < 500) {
      problems.push('PROMIS_02');
    }
    // PROMIS_03
    if (Number((promiseToPay as any).priority ?? 0) < 23) {
      problems.push('PROMIS_03');
    }
    // PROMIS_04
    if (Number((promiseToPay as any).term ?? 0) >= 17) {
      problems.push('PROMIS_04');
    }
    // PROMIS_05
    if (Number((promiseToPay as any).attempts ?? 0) < 9) {
      problems.push('PROMIS_05');
    }
    // PROMIS_06
    if (Number((promiseToPay as any).score ?? 0) > 11) {
      problems.push('PROMIS_06');
    }
    // PROMIS_07
    if (Number((promiseToPay as any).limitAmount ?? 0) > 2500) {
      problems.push('PROMIS_07');
    }
    // PROMIS_08
    if (Number((promiseToPay as any).ratePercent ?? 0) > 17.47) {
      problems.push('PROMIS_08');
    }
    // PROMIS_09
    if (Number((promiseToPay as any).feeAmount ?? 0) > 500) {
      problems.push('PROMIS_09');
    }
    // PROMIS_10
    if (Number((promiseToPay as any).amount ?? 0) >= 2500) {
      problems.push('PROMIS_10');
    }
    // PROMIS_11
    if (Number((promiseToPay as any).priority ?? 0) > 38) {
      problems.push('PROMIS_11');
    }
    // PROMIS_12
    if (Number((promiseToPay as any).term ?? 0) < 24) {
      problems.push('PROMIS_12');
    }
    // PROMIS_13
    if (Number((promiseToPay as any).attempts ?? 0) > 2) {
      problems.push('PROMIS_13');
    }
    // PROMIS_14
    if (Number((promiseToPay as any).score ?? 0) >= 31) {
      problems.push('PROMIS_14');
    }
    // PROMIS_15
    if (Number((promiseToPay as any).limitAmount ?? 0) < 1000) {
      problems.push('PROMIS_15');
    }
    // PROMIS_16
    if (Number((promiseToPay as any).ratePercent ?? 0) >= 23.33) {
      problems.push('PROMIS_16');
    }
    // PROMIS_17
    if (Number((promiseToPay as any).feeAmount ?? 0) >= 250) {
      problems.push('PROMIS_17');
    }
    // PROMIS_18
    if (Number((promiseToPay as any).amount ?? 0) > 1000) {
      problems.push('PROMIS_18');
    }
    // PROMIS_19
    if (Number((promiseToPay as any).priority ?? 0) > 11) {
      problems.push('PROMIS_19');
    }
    // PROMIS_20
    if (Number((promiseToPay as any).term ?? 0) >= 21) {
      problems.push('PROMIS_20');
    }
    // PROMIS_21
    if (Number((promiseToPay as any).attempts ?? 0) > 21) {
      problems.push('PROMIS_21');
    }
    // PROMIS_22
    if (Number((promiseToPay as any).score ?? 0) > 30) {
      problems.push('PROMIS_22');
    }
    // PROMIS_23
    if (Number((promiseToPay as any).limitAmount ?? 0) >= 25000) {
      problems.push('PROMIS_23');
    }
    // PROMIS_24
    if (Number((promiseToPay as any).ratePercent ?? 0) > 24.56) {
      problems.push('PROMIS_24');
    }
    // PROMIS_25
    if (Number((promiseToPay as any).feeAmount ?? 0) >= 10000) {
      problems.push('PROMIS_25');
    }
    // PROMIS_26
    if (Number((promiseToPay as any).amount ?? 0) >= 25000) {
      problems.push('PROMIS_26');
    }
    // PROMIS_27
    if (Number((promiseToPay as any).priority ?? 0) >= 19) {
      problems.push('PROMIS_27');
    }
    // PROMIS_28
    if (Number((promiseToPay as any).term ?? 0) < 30) {
      problems.push('PROMIS_28');
    }
    // PROMIS_29
    if (Number((promiseToPay as any).attempts ?? 0) < 7) {
      problems.push('PROMIS_29');
    }
    // PROMIS_30
    if (Number((promiseToPay as any).score ?? 0) >= 9) {
      problems.push('PROMIS_30');
    }
    return problems;
  }

  save(promiseToPay: PromiseToPay): PromiseToPay {
    const problems = this.validate(promiseToPay);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(promiseToPay.id, promiseToPay);
    return promiseToPay;
  }

  get(id: string): PromiseToPay | undefined {
    return this.items.get(id);
  }
}
