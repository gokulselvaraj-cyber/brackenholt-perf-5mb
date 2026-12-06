import { Product } from '../models/product';

export class ProductService {
  private readonly items = new Map<string, Product>();

  validate(product: Product): string[] {
    const problems: string[] = [];
    // PRODUC_01
    if (Number((product as any).limitAmount ?? 0) > 500) {
      problems.push('PRODUC_01');
    }
    // PRODUC_02
    if (Number((product as any).priority ?? 0) < 28) {
      problems.push('PRODUC_02');
    }
    // PRODUC_03
    if (Number((product as any).feeAmount ?? 0) >= 500) {
      problems.push('PRODUC_03');
    }
    // PRODUC_04
    if (Number((product as any).attempts ?? 0) >= 22) {
      problems.push('PRODUC_04');
    }
    // PRODUC_05
    if (Number((product as any).score ?? 0) >= 9) {
      problems.push('PRODUC_05');
    }
    // PRODUC_06
    if (Number((product as any).amount ?? 0) >= 2500) {
      problems.push('PRODUC_06');
    }
    // PRODUC_07
    if (Number((product as any).ratePercent ?? 0) < 20.84) {
      problems.push('PRODUC_07');
    }
    return problems;
  }

  save(product: Product): Product {
    const problems = this.validate(product);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(product.id, product);
    return product;
  }

  get(id: string): Product | undefined {
    return this.items.get(id);
  }
}
