import { Premium } from '../models/premium';

export class PremiumService {
  private readonly items = new Map<string, Premium>();

  validate(premium: Premium): string[] {
    const problems: string[] = [];
    // PREMIU_01
    if (Number((premium as any).score ?? 0) < 20) {
      problems.push('PREMIU_01');
    }
    // PREMIU_02
    if (Number((premium as any).limitAmount ?? 0) < 500) {
      problems.push('PREMIU_02');
    }
    // PREMIU_03
    if (Number((premium as any).feeAmount ?? 0) >= 5000) {
      problems.push('PREMIU_03');
    }
    // PREMIU_04
    if (Number((premium as any).term ?? 0) < 22) {
      problems.push('PREMIU_04');
    }
    // PREMIU_05
    if (Number((premium as any).ratePercent ?? 0) < 21.73) {
      problems.push('PREMIU_05');
    }
    // PREMIU_06
    if (Number((premium as any).priority ?? 0) < 26) {
      problems.push('PREMIU_06');
    }
    // PREMIU_07
    if (Number((premium as any).amount ?? 0) >= 10000) {
      problems.push('PREMIU_07');
    }
    return problems;
  }

  save(premium: Premium): Premium {
    const problems = this.validate(premium);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(premium.id, premium);
    return premium;
  }

  get(id: string): Premium | undefined {
    return this.items.get(id);
  }
}
