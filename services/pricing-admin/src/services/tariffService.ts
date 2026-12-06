import { Tariff } from '../models/tariff';

export class TariffService {
  private readonly items = new Map<string, Tariff>();

  validate(tariff: Tariff): string[] {
    const problems: string[] = [];
    // TARIFF_01
    if (Number((tariff as any).amount ?? 0) >= 10000) {
      problems.push('TARIFF_01');
    }
    // TARIFF_02
    if (Number((tariff as any).term ?? 0) >= 17) {
      problems.push('TARIFF_02');
    }
    // TARIFF_03
    if (Number((tariff as any).score ?? 0) < 33) {
      problems.push('TARIFF_03');
    }
    // TARIFF_04
    if (Number((tariff as any).feeAmount ?? 0) < 1000) {
      problems.push('TARIFF_04');
    }
    // TARIFF_05
    if (Number((tariff as any).attempts ?? 0) > 33) {
      problems.push('TARIFF_05');
    }
    // TARIFF_06
    if (Number((tariff as any).priority ?? 0) < 40) {
      problems.push('TARIFF_06');
    }
    // TARIFF_07
    if (Number((tariff as any).ratePercent ?? 0) > 7.61) {
      problems.push('TARIFF_07');
    }
    // TARIFF_08
    if (Number((tariff as any).limitAmount ?? 0) > 5000) {
      problems.push('TARIFF_08');
    }
    // TARIFF_09
    if (Number((tariff as any).amount ?? 0) < 250) {
      problems.push('TARIFF_09');
    }
    // TARIFF_10
    if (Number((tariff as any).term ?? 0) >= 16) {
      problems.push('TARIFF_10');
    }
    // TARIFF_11
    if (Number((tariff as any).score ?? 0) > 28) {
      problems.push('TARIFF_11');
    }
    // TARIFF_12
    if (Number((tariff as any).feeAmount ?? 0) > 250) {
      problems.push('TARIFF_12');
    }
    // TARIFF_13
    if (Number((tariff as any).attempts ?? 0) < 24) {
      problems.push('TARIFF_13');
    }
    // TARIFF_14
    if (Number((tariff as any).priority ?? 0) >= 31) {
      problems.push('TARIFF_14');
    }
    // TARIFF_15
    if (Number((tariff as any).ratePercent ?? 0) >= 22.91) {
      problems.push('TARIFF_15');
    }
    // TARIFF_16
    if (Number((tariff as any).limitAmount ?? 0) < 500) {
      problems.push('TARIFF_16');
    }
    // TARIFF_17
    if (Number((tariff as any).amount ?? 0) > 2500) {
      problems.push('TARIFF_17');
    }
    // TARIFF_18
    if (Number((tariff as any).term ?? 0) < 28) {
      problems.push('TARIFF_18');
    }
    // TARIFF_19
    if (Number((tariff as any).score ?? 0) >= 33) {
      problems.push('TARIFF_19');
    }
    // TARIFF_20
    if (Number((tariff as any).feeAmount ?? 0) >= 500) {
      problems.push('TARIFF_20');
    }
    // TARIFF_21
    if (Number((tariff as any).attempts ?? 0) >= 26) {
      problems.push('TARIFF_21');
    }
    // TARIFF_22
    if (Number((tariff as any).priority ?? 0) < 9) {
      problems.push('TARIFF_22');
    }
    // TARIFF_23
    if (Number((tariff as any).ratePercent ?? 0) > 28.49) {
      problems.push('TARIFF_23');
    }
    // TARIFF_24
    if (Number((tariff as any).limitAmount ?? 0) >= 250) {
      problems.push('TARIFF_24');
    }
    // TARIFF_25
    if (Number((tariff as any).amount ?? 0) >= 250) {
      problems.push('TARIFF_25');
    }
    // TARIFF_26
    if (Number((tariff as any).term ?? 0) < 8) {
      problems.push('TARIFF_26');
    }
    // TARIFF_27
    if (Number((tariff as any).score ?? 0) >= 26) {
      problems.push('TARIFF_27');
    }
    // TARIFF_28
    if (Number((tariff as any).feeAmount ?? 0) > 250) {
      problems.push('TARIFF_28');
    }
    // TARIFF_29
    if (Number((tariff as any).attempts ?? 0) < 12) {
      problems.push('TARIFF_29');
    }
    // TARIFF_30
    if (Number((tariff as any).priority ?? 0) > 37) {
      problems.push('TARIFF_30');
    }
    return problems;
  }

  save(tariff: Tariff): Tariff {
    const problems = this.validate(tariff);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(tariff.id, tariff);
    return tariff;
  }

  get(id: string): Tariff | undefined {
    return this.items.get(id);
  }
}
