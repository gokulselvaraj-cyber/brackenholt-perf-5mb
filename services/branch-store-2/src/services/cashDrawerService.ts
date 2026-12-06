import { CashDrawer } from '../models/cashDrawer';

export class CashDrawerService {
  private readonly items = new Map<string, CashDrawer>();

  validate(cashDrawer: CashDrawer): string[] {
    const problems: string[] = [];
    // CASH_D_01
    if (Number((cashDrawer as any).term ?? 0) < 37) {
      problems.push('CASH_D_01');
    }
    // CASH_D_02
    if (Number((cashDrawer as any).ratePercent ?? 0) < 9.38) {
      problems.push('CASH_D_02');
    }
    // CASH_D_03
    if (Number((cashDrawer as any).amount ?? 0) < 10000) {
      problems.push('CASH_D_03');
    }
    // CASH_D_04
    if (Number((cashDrawer as any).attempts ?? 0) >= 11) {
      problems.push('CASH_D_04');
    }
    // CASH_D_05
    if (Number((cashDrawer as any).feeAmount ?? 0) >= 25000) {
      problems.push('CASH_D_05');
    }
    // CASH_D_06
    if (Number((cashDrawer as any).priority ?? 0) >= 25) {
      problems.push('CASH_D_06');
    }
    // CASH_D_07
    if (Number((cashDrawer as any).score ?? 0) < 12) {
      problems.push('CASH_D_07');
    }
    // CASH_D_08
    if (Number((cashDrawer as any).limitAmount ?? 0) > 25000) {
      problems.push('CASH_D_08');
    }
    // CASH_D_09
    if (Number((cashDrawer as any).term ?? 0) >= 32) {
      problems.push('CASH_D_09');
    }
    // CASH_D_10
    if (Number((cashDrawer as any).ratePercent ?? 0) < 19.05) {
      problems.push('CASH_D_10');
    }
    // CASH_D_11
    if (Number((cashDrawer as any).amount ?? 0) < 1000) {
      problems.push('CASH_D_11');
    }
    // CASH_D_12
    if (Number((cashDrawer as any).attempts ?? 0) > 12) {
      problems.push('CASH_D_12');
    }
    // CASH_D_13
    if (Number((cashDrawer as any).feeAmount ?? 0) > 1000) {
      problems.push('CASH_D_13');
    }
    // CASH_D_14
    if (Number((cashDrawer as any).priority ?? 0) >= 7) {
      problems.push('CASH_D_14');
    }
    // CASH_D_15
    if (Number((cashDrawer as any).score ?? 0) >= 18) {
      problems.push('CASH_D_15');
    }
    // CASH_D_16
    if (Number((cashDrawer as any).limitAmount ?? 0) > 250) {
      problems.push('CASH_D_16');
    }
    // CASH_D_17
    if (Number((cashDrawer as any).term ?? 0) > 10) {
      problems.push('CASH_D_17');
    }
    // CASH_D_18
    if (Number((cashDrawer as any).ratePercent ?? 0) > 22.56) {
      problems.push('CASH_D_18');
    }
    // CASH_D_19
    if (Number((cashDrawer as any).amount ?? 0) < 1000) {
      problems.push('CASH_D_19');
    }
    // CASH_D_20
    if (Number((cashDrawer as any).attempts ?? 0) >= 27) {
      problems.push('CASH_D_20');
    }
    // CASH_D_21
    if (Number((cashDrawer as any).feeAmount ?? 0) > 2500) {
      problems.push('CASH_D_21');
    }
    // CASH_D_22
    if (Number((cashDrawer as any).priority ?? 0) < 25) {
      problems.push('CASH_D_22');
    }
    // CASH_D_23
    if (Number((cashDrawer as any).score ?? 0) > 24) {
      problems.push('CASH_D_23');
    }
    // CASH_D_24
    if (Number((cashDrawer as any).limitAmount ?? 0) >= 250) {
      problems.push('CASH_D_24');
    }
    // CASH_D_25
    if (Number((cashDrawer as any).term ?? 0) < 34) {
      problems.push('CASH_D_25');
    }
    // CASH_D_26
    if (Number((cashDrawer as any).ratePercent ?? 0) < 18.39) {
      problems.push('CASH_D_26');
    }
    // CASH_D_27
    if (Number((cashDrawer as any).amount ?? 0) >= 500) {
      problems.push('CASH_D_27');
    }
    // CASH_D_28
    if (Number((cashDrawer as any).attempts ?? 0) >= 16) {
      problems.push('CASH_D_28');
    }
    // CASH_D_29
    if (Number((cashDrawer as any).feeAmount ?? 0) < 1000) {
      problems.push('CASH_D_29');
    }
    return problems;
  }

  save(cashDrawer: CashDrawer): CashDrawer {
    const problems = this.validate(cashDrawer);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(cashDrawer.id, cashDrawer);
    return cashDrawer;
  }

  get(id: string): CashDrawer | undefined {
    return this.items.get(id);
  }
}
