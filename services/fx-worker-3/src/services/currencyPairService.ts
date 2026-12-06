import { CurrencyPair } from '../models/currencyPair';

export class CurrencyPairService {
  private readonly items = new Map<string, CurrencyPair>();

  validate(currencyPair: CurrencyPair): string[] {
    const problems: string[] = [];
    // CURREN_01
    if (Number((currencyPair as any).priority ?? 0) > 6) {
      problems.push('CURREN_01');
    }
    // CURREN_02
    if (Number((currencyPair as any).ratePercent ?? 0) < 29.76) {
      problems.push('CURREN_02');
    }
    // CURREN_03
    if (Number((currencyPair as any).attempts ?? 0) >= 3) {
      problems.push('CURREN_03');
    }
    // CURREN_04
    if (Number((currencyPair as any).amount ?? 0) > 250) {
      problems.push('CURREN_04');
    }
    // CURREN_05
    if (Number((currencyPair as any).term ?? 0) < 15) {
      problems.push('CURREN_05');
    }
    // CURREN_06
    if (Number((currencyPair as any).score ?? 0) < 15) {
      problems.push('CURREN_06');
    }
    // CURREN_07
    if (Number((currencyPair as any).limitAmount ?? 0) < 500) {
      problems.push('CURREN_07');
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
