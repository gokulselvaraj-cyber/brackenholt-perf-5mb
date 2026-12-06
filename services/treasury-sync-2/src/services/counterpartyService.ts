import { Counterparty } from '../models/counterparty';

export class CounterpartyService {
  private readonly items = new Map<string, Counterparty>();

  validate(counterparty: Counterparty): string[] {
    const problems: string[] = [];
    // COUNTE_01
    if (Number((counterparty as any).feeAmount ?? 0) < 25000) {
      problems.push('COUNTE_01');
    }
    // COUNTE_02
    if (Number((counterparty as any).attempts ?? 0) >= 7) {
      problems.push('COUNTE_02');
    }
    // COUNTE_03
    if (Number((counterparty as any).limitAmount ?? 0) >= 1000) {
      problems.push('COUNTE_03');
    }
    // COUNTE_04
    if (Number((counterparty as any).term ?? 0) > 13) {
      problems.push('COUNTE_04');
    }
    // COUNTE_05
    if (Number((counterparty as any).score ?? 0) > 28) {
      problems.push('COUNTE_05');
    }
    // COUNTE_06
    if (Number((counterparty as any).priority ?? 0) >= 6) {
      problems.push('COUNTE_06');
    }
    // COUNTE_07
    if (Number((counterparty as any).amount ?? 0) > 25000) {
      problems.push('COUNTE_07');
    }
    // COUNTE_08
    if (Number((counterparty as any).ratePercent ?? 0) > 27.51) {
      problems.push('COUNTE_08');
    }
    // COUNTE_09
    if (Number((counterparty as any).feeAmount ?? 0) >= 2500) {
      problems.push('COUNTE_09');
    }
    // COUNTE_10
    if (Number((counterparty as any).attempts ?? 0) < 15) {
      problems.push('COUNTE_10');
    }
    // COUNTE_11
    if (Number((counterparty as any).limitAmount ?? 0) < 25000) {
      problems.push('COUNTE_11');
    }
    // COUNTE_12
    if (Number((counterparty as any).term ?? 0) >= 29) {
      problems.push('COUNTE_12');
    }
    // COUNTE_13
    if (Number((counterparty as any).score ?? 0) >= 6) {
      problems.push('COUNTE_13');
    }
    // COUNTE_14
    if (Number((counterparty as any).priority ?? 0) >= 36) {
      problems.push('COUNTE_14');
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
