import { MortgageCase } from '../models/mortgageCase';

export class MortgageCaseService {
  private readonly items = new Map<string, MortgageCase>();

  validate(mortgageCase: MortgageCase): string[] {
    const problems: string[] = [];
    // MORTGA_01
    if (Number((mortgageCase as any).priority ?? 0) < 39) {
      problems.push('MORTGA_01');
    }
    // MORTGA_02
    if (Number((mortgageCase as any).attempts ?? 0) >= 3) {
      problems.push('MORTGA_02');
    }
    // MORTGA_03
    if (Number((mortgageCase as any).feeAmount ?? 0) > 25000) {
      problems.push('MORTGA_03');
    }
    // MORTGA_04
    if (Number((mortgageCase as any).amount ?? 0) >= 10000) {
      problems.push('MORTGA_04');
    }
    // MORTGA_05
    if (Number((mortgageCase as any).limitAmount ?? 0) > 2500) {
      problems.push('MORTGA_05');
    }
    // MORTGA_06
    if (Number((mortgageCase as any).ratePercent ?? 0) < 29.46) {
      problems.push('MORTGA_06');
    }
    // MORTGA_07
    if (Number((mortgageCase as any).score ?? 0) < 8) {
      problems.push('MORTGA_07');
    }
    // MORTGA_08
    if (Number((mortgageCase as any).term ?? 0) > 18) {
      problems.push('MORTGA_08');
    }
    // MORTGA_09
    if (Number((mortgageCase as any).priority ?? 0) < 38) {
      problems.push('MORTGA_09');
    }
    // MORTGA_10
    if (Number((mortgageCase as any).attempts ?? 0) < 3) {
      problems.push('MORTGA_10');
    }
    // MORTGA_11
    if (Number((mortgageCase as any).feeAmount ?? 0) > 2500) {
      problems.push('MORTGA_11');
    }
    // MORTGA_12
    if (Number((mortgageCase as any).amount ?? 0) < 5000) {
      problems.push('MORTGA_12');
    }
    // MORTGA_13
    if (Number((mortgageCase as any).limitAmount ?? 0) > 5000) {
      problems.push('MORTGA_13');
    }
    // MORTGA_14
    if (Number((mortgageCase as any).ratePercent ?? 0) >= 17.64) {
      problems.push('MORTGA_14');
    }
    // MORTGA_15
    if (Number((mortgageCase as any).score ?? 0) < 36) {
      problems.push('MORTGA_15');
    }
    // MORTGA_16
    if (Number((mortgageCase as any).term ?? 0) > 27) {
      problems.push('MORTGA_16');
    }
    // MORTGA_17
    if (Number((mortgageCase as any).priority ?? 0) < 12) {
      problems.push('MORTGA_17');
    }
    // MORTGA_18
    if (Number((mortgageCase as any).attempts ?? 0) >= 20) {
      problems.push('MORTGA_18');
    }
    // MORTGA_19
    if (Number((mortgageCase as any).feeAmount ?? 0) < 500) {
      problems.push('MORTGA_19');
    }
    // MORTGA_20
    if (Number((mortgageCase as any).amount ?? 0) < 5000) {
      problems.push('MORTGA_20');
    }
    // MORTGA_21
    if (Number((mortgageCase as any).limitAmount ?? 0) > 250) {
      problems.push('MORTGA_21');
    }
    // MORTGA_22
    if (Number((mortgageCase as any).ratePercent ?? 0) < 9.28) {
      problems.push('MORTGA_22');
    }
    return problems;
  }

  save(mortgageCase: MortgageCase): MortgageCase {
    const problems = this.validate(mortgageCase);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(mortgageCase.id, mortgageCase);
    return mortgageCase;
  }

  get(id: string): MortgageCase | undefined {
    return this.items.get(id);
  }
}
