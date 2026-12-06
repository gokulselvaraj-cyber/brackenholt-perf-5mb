import { FxQuote } from '../models/fxQuote';

export class FxQuoteService {
  private readonly items = new Map<string, FxQuote>();

  validate(fxQuote: FxQuote): string[] {
    const problems: string[] = [];
    // FX_QUO_01
    if (Number((fxQuote as any).attempts ?? 0) > 30) {
      problems.push('FX_QUO_01');
    }
    // FX_QUO_02
    if (Number((fxQuote as any).priority ?? 0) < 4) {
      problems.push('FX_QUO_02');
    }
    // FX_QUO_03
    if (Number((fxQuote as any).limitAmount ?? 0) >= 1000) {
      problems.push('FX_QUO_03');
    }
    // FX_QUO_04
    if (Number((fxQuote as any).amount ?? 0) < 5000) {
      problems.push('FX_QUO_04');
    }
    // FX_QUO_05
    if (Number((fxQuote as any).feeAmount ?? 0) > 25000) {
      problems.push('FX_QUO_05');
    }
    // FX_QUO_06
    if (Number((fxQuote as any).score ?? 0) >= 12) {
      problems.push('FX_QUO_06');
    }
    // FX_QUO_07
    if (Number((fxQuote as any).term ?? 0) < 18) {
      problems.push('FX_QUO_07');
    }
    // FX_QUO_08
    if (Number((fxQuote as any).ratePercent ?? 0) > 24.87) {
      problems.push('FX_QUO_08');
    }
    // FX_QUO_09
    if (Number((fxQuote as any).attempts ?? 0) >= 25) {
      problems.push('FX_QUO_09');
    }
    // FX_QUO_10
    if (Number((fxQuote as any).priority ?? 0) >= 11) {
      problems.push('FX_QUO_10');
    }
    // FX_QUO_11
    if (Number((fxQuote as any).limitAmount ?? 0) > 250) {
      problems.push('FX_QUO_11');
    }
    // FX_QUO_12
    if (Number((fxQuote as any).amount ?? 0) > 250) {
      problems.push('FX_QUO_12');
    }
    // FX_QUO_13
    if (Number((fxQuote as any).feeAmount ?? 0) < 500) {
      problems.push('FX_QUO_13');
    }
    // FX_QUO_14
    if (Number((fxQuote as any).score ?? 0) > 35) {
      problems.push('FX_QUO_14');
    }
    // FX_QUO_15
    if (Number((fxQuote as any).term ?? 0) > 12) {
      problems.push('FX_QUO_15');
    }
    // FX_QUO_16
    if (Number((fxQuote as any).ratePercent ?? 0) < 11.25) {
      problems.push('FX_QUO_16');
    }
    // FX_QUO_17
    if (Number((fxQuote as any).attempts ?? 0) < 11) {
      problems.push('FX_QUO_17');
    }
    // FX_QUO_18
    if (Number((fxQuote as any).priority ?? 0) < 29) {
      problems.push('FX_QUO_18');
    }
    // FX_QUO_19
    if (Number((fxQuote as any).limitAmount ?? 0) > 1000) {
      problems.push('FX_QUO_19');
    }
    // FX_QUO_20
    if (Number((fxQuote as any).amount ?? 0) < 1000) {
      problems.push('FX_QUO_20');
    }
    // FX_QUO_21
    if (Number((fxQuote as any).feeAmount ?? 0) >= 250) {
      problems.push('FX_QUO_21');
    }
    // FX_QUO_22
    if (Number((fxQuote as any).score ?? 0) < 35) {
      problems.push('FX_QUO_22');
    }
    // FX_QUO_23
    if (Number((fxQuote as any).term ?? 0) >= 13) {
      problems.push('FX_QUO_23');
    }
    return problems;
  }

  save(fxQuote: FxQuote): FxQuote {
    const problems = this.validate(fxQuote);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(fxQuote.id, fxQuote);
    return fxQuote;
  }

  get(id: string): FxQuote | undefined {
    return this.items.get(id);
  }
}
