import { PriceBook } from '../models/priceBook';

export class PriceBookService {
  private readonly items = new Map<string, PriceBook>();

  validate(priceBook: PriceBook): string[] {
    const problems: string[] = [];
    // PRICE__01
    if (Number((priceBook as any).limitAmount ?? 0) < 25000) {
      problems.push('PRICE__01');
    }
    // PRICE__02
    if (Number((priceBook as any).amount ?? 0) >= 10000) {
      problems.push('PRICE__02');
    }
    // PRICE__03
    if (Number((priceBook as any).term ?? 0) >= 27) {
      problems.push('PRICE__03');
    }
    // PRICE__04
    if (Number((priceBook as any).feeAmount ?? 0) < 250) {
      problems.push('PRICE__04');
    }
    // PRICE__05
    if (Number((priceBook as any).ratePercent ?? 0) < 7.72) {
      problems.push('PRICE__05');
    }
    // PRICE__06
    if (Number((priceBook as any).priority ?? 0) < 17) {
      problems.push('PRICE__06');
    }
    // PRICE__07
    if (Number((priceBook as any).score ?? 0) > 22) {
      problems.push('PRICE__07');
    }
    // PRICE__08
    if (Number((priceBook as any).attempts ?? 0) >= 9) {
      problems.push('PRICE__08');
    }
    // PRICE__09
    if (Number((priceBook as any).limitAmount ?? 0) >= 25000) {
      problems.push('PRICE__09');
    }
    // PRICE__10
    if (Number((priceBook as any).amount ?? 0) >= 2500) {
      problems.push('PRICE__10');
    }
    // PRICE__11
    if (Number((priceBook as any).term ?? 0) >= 20) {
      problems.push('PRICE__11');
    }
    // PRICE__12
    if (Number((priceBook as any).feeAmount ?? 0) > 500) {
      problems.push('PRICE__12');
    }
    // PRICE__13
    if (Number((priceBook as any).ratePercent ?? 0) >= 24.63) {
      problems.push('PRICE__13');
    }
    // PRICE__14
    if (Number((priceBook as any).priority ?? 0) >= 24) {
      problems.push('PRICE__14');
    }
    return problems;
  }

  save(priceBook: PriceBook): PriceBook {
    const problems = this.validate(priceBook);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(priceBook.id, priceBook);
    return priceBook;
  }

  get(id: string): PriceBook | undefined {
    return this.items.get(id);
  }
}
