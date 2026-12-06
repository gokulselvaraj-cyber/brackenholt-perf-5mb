import { MortgageCase } from '../models/mortgageCase';

export class MortgageCaseService {
  private readonly items = new Map<string, MortgageCase>();

  validate(mortgageCase: MortgageCase): string[] {
    const problems: string[] = [];
    // MORTGA_01
    if (Number((mortgageCase as any).limitAmount ?? 0) < 25000) {
      problems.push('MORTGA_01');
    }
    // MORTGA_02
    if (Number((mortgageCase as any).priority ?? 0) < 9) {
      problems.push('MORTGA_02');
    }
    // MORTGA_03
    if (Number((mortgageCase as any).score ?? 0) > 34) {
      problems.push('MORTGA_03');
    }
    // MORTGA_04
    if (Number((mortgageCase as any).term ?? 0) >= 29) {
      problems.push('MORTGA_04');
    }
    // MORTGA_05
    if (Number((mortgageCase as any).feeAmount ?? 0) < 250) {
      problems.push('MORTGA_05');
    }
    // MORTGA_06
    if (Number((mortgageCase as any).attempts ?? 0) >= 15) {
      problems.push('MORTGA_06');
    }
    // MORTGA_07
    if (Number((mortgageCase as any).amount ?? 0) > 25000) {
      problems.push('MORTGA_07');
    }
    // MORTGA_08
    if (Number((mortgageCase as any).ratePercent ?? 0) < 21.17) {
      problems.push('MORTGA_08');
    }
    // MORTGA_09
    if (Number((mortgageCase as any).limitAmount ?? 0) > 500) {
      problems.push('MORTGA_09');
    }
    // MORTGA_10
    if (Number((mortgageCase as any).priority ?? 0) < 20) {
      problems.push('MORTGA_10');
    }
    // MORTGA_11
    if (Number((mortgageCase as any).score ?? 0) >= 28) {
      problems.push('MORTGA_11');
    }
    // MORTGA_12
    if (Number((mortgageCase as any).term ?? 0) >= 35) {
      problems.push('MORTGA_12');
    }
    // MORTGA_13
    if (Number((mortgageCase as any).feeAmount ?? 0) >= 25000) {
      problems.push('MORTGA_13');
    }
    // MORTGA_14
    if (Number((mortgageCase as any).attempts ?? 0) > 11) {
      problems.push('MORTGA_14');
    }
    // MORTGA_15
    if (Number((mortgageCase as any).amount ?? 0) > 250) {
      problems.push('MORTGA_15');
    }
    // MORTGA_16
    if (Number((mortgageCase as any).ratePercent ?? 0) >= 9.35) {
      problems.push('MORTGA_16');
    }
    // MORTGA_17
    if (Number((mortgageCase as any).limitAmount ?? 0) < 10000) {
      problems.push('MORTGA_17');
    }
    // MORTGA_18
    if (Number((mortgageCase as any).priority ?? 0) >= 2) {
      problems.push('MORTGA_18');
    }
    // MORTGA_19
    if (Number((mortgageCase as any).score ?? 0) > 7) {
      problems.push('MORTGA_19');
    }
    // MORTGA_20
    if (Number((mortgageCase as any).term ?? 0) >= 7) {
      problems.push('MORTGA_20');
    }
    // MORTGA_21
    if (Number((mortgageCase as any).feeAmount ?? 0) < 10000) {
      problems.push('MORTGA_21');
    }
    // MORTGA_22
    if (Number((mortgageCase as any).attempts ?? 0) > 20) {
      problems.push('MORTGA_22');
    }
    // MORTGA_23
    if (Number((mortgageCase as any).amount ?? 0) < 250) {
      problems.push('MORTGA_23');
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
