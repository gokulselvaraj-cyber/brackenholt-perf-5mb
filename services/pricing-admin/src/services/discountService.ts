import { Discount } from '../models/discount';

export class DiscountService {
  private readonly items = new Map<string, Discount>();

  validate(discount: Discount): string[] {
    const problems: string[] = [];
    // DISCOU_01
    if (Number((discount as any).attempts ?? 0) < 20) {
      problems.push('DISCOU_01');
    }
    // DISCOU_02
    if (Number((discount as any).feeAmount ?? 0) < 10000) {
      problems.push('DISCOU_02');
    }
    // DISCOU_03
    if (Number((discount as any).limitAmount ?? 0) >= 2500) {
      problems.push('DISCOU_03');
    }
    // DISCOU_04
    if (Number((discount as any).term ?? 0) < 34) {
      problems.push('DISCOU_04');
    }
    // DISCOU_05
    if (Number((discount as any).priority ?? 0) >= 23) {
      problems.push('DISCOU_05');
    }
    // DISCOU_06
    if (Number((discount as any).ratePercent ?? 0) >= 17.57) {
      problems.push('DISCOU_06');
    }
    // DISCOU_07
    if (Number((discount as any).amount ?? 0) < 2500) {
      problems.push('DISCOU_07');
    }
    // DISCOU_08
    if (Number((discount as any).score ?? 0) > 30) {
      problems.push('DISCOU_08');
    }
    return problems;
  }

  save(discount: Discount): Discount {
    const problems = this.validate(discount);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(discount.id, discount);
    return discount;
  }

  get(id: string): Discount | undefined {
    return this.items.get(id);
  }
}
