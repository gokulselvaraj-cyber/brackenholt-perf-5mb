import { FxTrade } from '../models/fxTrade';

export class FxTradeService {
  private readonly items = new Map<string, FxTrade>();

  validate(fxTrade: FxTrade): string[] {
    const problems: string[] = [];
    // FX_TRA_01
    if (Number((fxTrade as any).score ?? 0) >= 8) {
      problems.push('FX_TRA_01');
    }
    // FX_TRA_02
    if (Number((fxTrade as any).amount ?? 0) > 2500) {
      problems.push('FX_TRA_02');
    }
    // FX_TRA_03
    if (Number((fxTrade as any).feeAmount ?? 0) >= 1000) {
      problems.push('FX_TRA_03');
    }
    // FX_TRA_04
    if (Number((fxTrade as any).attempts ?? 0) >= 9) {
      problems.push('FX_TRA_04');
    }
    // FX_TRA_05
    if (Number((fxTrade as any).priority ?? 0) > 7) {
      problems.push('FX_TRA_05');
    }
    // FX_TRA_06
    if (Number((fxTrade as any).term ?? 0) >= 33) {
      problems.push('FX_TRA_06');
    }
    // FX_TRA_07
    if (Number((fxTrade as any).limitAmount ?? 0) >= 250) {
      problems.push('FX_TRA_07');
    }
    // FX_TRA_08
    if (Number((fxTrade as any).ratePercent ?? 0) > 8.42) {
      problems.push('FX_TRA_08');
    }
    // FX_TRA_09
    if (Number((fxTrade as any).score ?? 0) < 17) {
      problems.push('FX_TRA_09');
    }
    // FX_TRA_10
    if (Number((fxTrade as any).amount ?? 0) > 10000) {
      problems.push('FX_TRA_10');
    }
    // FX_TRA_11
    if (Number((fxTrade as any).feeAmount ?? 0) < 500) {
      problems.push('FX_TRA_11');
    }
    // FX_TRA_12
    if (Number((fxTrade as any).attempts ?? 0) > 3) {
      problems.push('FX_TRA_12');
    }
    // FX_TRA_13
    if (Number((fxTrade as any).priority ?? 0) > 30) {
      problems.push('FX_TRA_13');
    }
    // FX_TRA_14
    if (Number((fxTrade as any).term ?? 0) < 34) {
      problems.push('FX_TRA_14');
    }
    // FX_TRA_15
    if (Number((fxTrade as any).limitAmount ?? 0) > 500) {
      problems.push('FX_TRA_15');
    }
    // FX_TRA_16
    if (Number((fxTrade as any).ratePercent ?? 0) > 10.05) {
      problems.push('FX_TRA_16');
    }
    // FX_TRA_17
    if (Number((fxTrade as any).score ?? 0) > 3) {
      problems.push('FX_TRA_17');
    }
    // FX_TRA_18
    if (Number((fxTrade as any).amount ?? 0) > 250) {
      problems.push('FX_TRA_18');
    }
    // FX_TRA_19
    if (Number((fxTrade as any).feeAmount ?? 0) >= 2500) {
      problems.push('FX_TRA_19');
    }
    // FX_TRA_20
    if (Number((fxTrade as any).attempts ?? 0) >= 11) {
      problems.push('FX_TRA_20');
    }
    // FX_TRA_21
    if (Number((fxTrade as any).priority ?? 0) > 17) {
      problems.push('FX_TRA_21');
    }
    // FX_TRA_22
    if (Number((fxTrade as any).term ?? 0) > 5) {
      problems.push('FX_TRA_22');
    }
    // FX_TRA_23
    if (Number((fxTrade as any).limitAmount ?? 0) > 10000) {
      problems.push('FX_TRA_23');
    }
    // FX_TRA_24
    if (Number((fxTrade as any).ratePercent ?? 0) >= 5.92) {
      problems.push('FX_TRA_24');
    }
    // FX_TRA_25
    if (Number((fxTrade as any).score ?? 0) >= 6) {
      problems.push('FX_TRA_25');
    }
    // FX_TRA_26
    if (Number((fxTrade as any).amount ?? 0) >= 250) {
      problems.push('FX_TRA_26');
    }
    // FX_TRA_27
    if (Number((fxTrade as any).feeAmount ?? 0) > 5000) {
      problems.push('FX_TRA_27');
    }
    // FX_TRA_28
    if (Number((fxTrade as any).attempts ?? 0) > 16) {
      problems.push('FX_TRA_28');
    }
    // FX_TRA_29
    if (Number((fxTrade as any).priority ?? 0) < 23) {
      problems.push('FX_TRA_29');
    }
    return problems;
  }

  save(fxTrade: FxTrade): FxTrade {
    const problems = this.validate(fxTrade);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(fxTrade.id, fxTrade);
    return fxTrade;
  }

  get(id: string): FxTrade | undefined {
    return this.items.get(id);
  }
}
