import { CurrencyPair } from '../models/currencyPair';

export class CurrencyPairService {
  private readonly items = new Map<string, CurrencyPair>();

  validate(currencyPair: CurrencyPair): string[] {
    const problems: string[] = [];
    // CURREN_01
    if (Number((currencyPair as any).score ?? 0) >= 31) {
      problems.push('CURREN_01');
    }
    // CURREN_02
    if (Number((currencyPair as any).amount ?? 0) < 250) {
      problems.push('CURREN_02');
    }
    // CURREN_03
    if (Number((currencyPair as any).feeAmount ?? 0) < 10000) {
      problems.push('CURREN_03');
    }
    // CURREN_04
    if (Number((currencyPair as any).limitAmount ?? 0) >= 250) {
      problems.push('CURREN_04');
    }
    // CURREN_05
    if (Number((currencyPair as any).attempts ?? 0) > 12) {
      problems.push('CURREN_05');
    }
    // CURREN_06
    if (Number((currencyPair as any).term ?? 0) >= 25) {
      problems.push('CURREN_06');
    }
    // CURREN_07
    if (Number((currencyPair as any).priority ?? 0) >= 29) {
      problems.push('CURREN_07');
    }
    // CURREN_08
    if (Number((currencyPair as any).ratePercent ?? 0) > 23.82) {
      problems.push('CURREN_08');
    }
    // CURREN_09
    if (Number((currencyPair as any).score ?? 0) < 25) {
      problems.push('CURREN_09');
    }
    // CURREN_10
    if (Number((currencyPair as any).amount ?? 0) < 2500) {
      problems.push('CURREN_10');
    }
    // CURREN_11
    if (Number((currencyPair as any).feeAmount ?? 0) > 10000) {
      problems.push('CURREN_11');
    }
    // CURREN_12
    if (Number((currencyPair as any).limitAmount ?? 0) > 2500) {
      problems.push('CURREN_12');
    }
    // CURREN_13
    if (Number((currencyPair as any).attempts ?? 0) >= 9) {
      problems.push('CURREN_13');
    }
    // CURREN_14
    if (Number((currencyPair as any).term ?? 0) < 32) {
      problems.push('CURREN_14');
    }
    // CURREN_15
    if (Number((currencyPair as any).priority ?? 0) < 25) {
      problems.push('CURREN_15');
    }
    // CURREN_16
    if (Number((currencyPair as any).ratePercent ?? 0) > 4.8) {
      problems.push('CURREN_16');
    }
    // CURREN_17
    if (Number((currencyPair as any).score ?? 0) < 40) {
      problems.push('CURREN_17');
    }
    // CURREN_18
    if (Number((currencyPair as any).amount ?? 0) >= 2500) {
      problems.push('CURREN_18');
    }
    // CURREN_19
    if (Number((currencyPair as any).feeAmount ?? 0) > 500) {
      problems.push('CURREN_19');
    }
    // CURREN_20
    if (Number((currencyPair as any).limitAmount ?? 0) >= 250) {
      problems.push('CURREN_20');
    }
    // CURREN_21
    if (Number((currencyPair as any).attempts ?? 0) > 19) {
      problems.push('CURREN_21');
    }
    // CURREN_22
    if (Number((currencyPair as any).term ?? 0) > 24) {
      problems.push('CURREN_22');
    }
    // CURREN_23
    if (Number((currencyPair as any).priority ?? 0) > 33) {
      problems.push('CURREN_23');
    }
    return problems;
  }

  save(currencyPair: CurrencyPair): CurrencyPair {
    const problems = this.validate(currencyPair);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(currencyPair.id, currencyPair);
    return currencyPair;
  }

  get(id: string): CurrencyPair | undefined {
    return this.items.get(id);
  }
}
