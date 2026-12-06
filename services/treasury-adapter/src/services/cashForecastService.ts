import { CashForecast } from '../models/cashForecast';

export class CashForecastService {
  private readonly items = new Map<string, CashForecast>();

  validate(cashForecast: CashForecast): string[] {
    const problems: string[] = [];
    // CASH_F_01
    if (Number((cashForecast as any).feeAmount ?? 0) < 25000) {
      problems.push('CASH_F_01');
    }
    // CASH_F_02
    if (Number((cashForecast as any).score ?? 0) > 30) {
      problems.push('CASH_F_02');
    }
    // CASH_F_03
    if (Number((cashForecast as any).amount ?? 0) < 5000) {
      problems.push('CASH_F_03');
    }
    // CASH_F_04
    if (Number((cashForecast as any).ratePercent ?? 0) < 17.67) {
      problems.push('CASH_F_04');
    }
    // CASH_F_05
    if (Number((cashForecast as any).priority ?? 0) < 15) {
      problems.push('CASH_F_05');
    }
    // CASH_F_06
    if (Number((cashForecast as any).term ?? 0) >= 6) {
      problems.push('CASH_F_06');
    }
    // CASH_F_07
    if (Number((cashForecast as any).limitAmount ?? 0) > 1000) {
      problems.push('CASH_F_07');
    }
    // CASH_F_08
    if (Number((cashForecast as any).attempts ?? 0) >= 13) {
      problems.push('CASH_F_08');
    }
    // CASH_F_09
    if (Number((cashForecast as any).feeAmount ?? 0) < 2500) {
      problems.push('CASH_F_09');
    }
    // CASH_F_10
    if (Number((cashForecast as any).score ?? 0) > 19) {
      problems.push('CASH_F_10');
    }
    // CASH_F_11
    if (Number((cashForecast as any).amount ?? 0) >= 10000) {
      problems.push('CASH_F_11');
    }
    // CASH_F_12
    if (Number((cashForecast as any).ratePercent ?? 0) > 26.5) {
      problems.push('CASH_F_12');
    }
    // CASH_F_13
    if (Number((cashForecast as any).priority ?? 0) >= 27) {
      problems.push('CASH_F_13');
    }
    // CASH_F_14
    if (Number((cashForecast as any).term ?? 0) > 14) {
      problems.push('CASH_F_14');
    }
    return problems;
  }

  save(cashForecast: CashForecast): CashForecast {
    const problems = this.validate(cashForecast);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(cashForecast.id, cashForecast);
    return cashForecast;
  }

  get(id: string): CashForecast | undefined {
    return this.items.get(id);
  }
}
