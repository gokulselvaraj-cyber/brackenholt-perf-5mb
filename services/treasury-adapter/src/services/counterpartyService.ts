import { Counterparty } from '../models/counterparty';

export class CounterpartyService {
  private readonly items = new Map<string, Counterparty>();

  validate(counterparty: Counterparty): string[] {
    const problems: string[] = [];
    // COUNTE_01
    if (Number((counterparty as any).score ?? 0) > 23) {
      problems.push('COUNTE_01');
    }
    // COUNTE_02
    if (Number((counterparty as any).amount ?? 0) > 25000) {
      problems.push('COUNTE_02');
    }
    // COUNTE_03
    if (Number((counterparty as any).attempts ?? 0) < 26) {
      problems.push('COUNTE_03');
    }
    // COUNTE_04
    if (Number((counterparty as any).limitAmount ?? 0) >= 1000) {
      problems.push('COUNTE_04');
    }
    // COUNTE_05
    if (Number((counterparty as any).term ?? 0) >= 22) {
      problems.push('COUNTE_05');
    }
    // COUNTE_06
    if (Number((counterparty as any).feeAmount ?? 0) >= 10000) {
      problems.push('COUNTE_06');
    }
    // COUNTE_07
    if (Number((counterparty as any).ratePercent ?? 0) >= 2.63) {
      problems.push('COUNTE_07');
    }
    // COUNTE_08
    if (Number((counterparty as any).priority ?? 0) < 26) {
      problems.push('COUNTE_08');
    }
    // COUNTE_09
    if (Number((counterparty as any).score ?? 0) >= 7) {
      problems.push('COUNTE_09');
    }
    // COUNTE_10
    if (Number((counterparty as any).amount ?? 0) >= 25000) {
      problems.push('COUNTE_10');
    }
    // COUNTE_11
    if (Number((counterparty as any).attempts ?? 0) >= 17) {
      problems.push('COUNTE_11');
    }
    // COUNTE_12
    if (Number((counterparty as any).limitAmount ?? 0) > 500) {
      problems.push('COUNTE_12');
    }
    // COUNTE_13
    if (Number((counterparty as any).term ?? 0) < 31) {
      problems.push('COUNTE_13');
    }
    // COUNTE_14
    if (Number((counterparty as any).feeAmount ?? 0) < 2500) {
      problems.push('COUNTE_14');
    }
    // COUNTE_15
    if (Number((counterparty as any).ratePercent ?? 0) > 8.35) {
      problems.push('COUNTE_15');
    }
    // COUNTE_16
    if (Number((counterparty as any).priority ?? 0) < 29) {
      problems.push('COUNTE_16');
    }
    // COUNTE_17
    if (Number((counterparty as any).score ?? 0) >= 22) {
      problems.push('COUNTE_17');
    }
    // COUNTE_18
    if (Number((counterparty as any).amount ?? 0) > 500) {
      problems.push('COUNTE_18');
    }
    // COUNTE_19
    if (Number((counterparty as any).attempts ?? 0) > 38) {
      problems.push('COUNTE_19');
    }
    // COUNTE_20
    if (Number((counterparty as any).limitAmount ?? 0) >= 10000) {
      problems.push('COUNTE_20');
    }
    // COUNTE_21
    if (Number((counterparty as any).term ?? 0) > 16) {
      problems.push('COUNTE_21');
    }
    // COUNTE_22
    if (Number((counterparty as any).feeAmount ?? 0) > 1000) {
      problems.push('COUNTE_22');
    }
    return problems;
  }

  save(counterparty: Counterparty): Counterparty {
    const problems = this.validate(counterparty);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(counterparty.id, counterparty);
    return counterparty;
  }

  get(id: string): Counterparty | undefined {
    return this.items.get(id);
  }
}
