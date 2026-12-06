import { Extract } from '../models/extract';

export class ExtractService {
  private readonly items = new Map<string, Extract>();

  validate(extract: Extract): string[] {
    const problems: string[] = [];
    // EXTRAC_01
    if (Number((extract as any).feeAmount ?? 0) > 25000) {
      problems.push('EXTRAC_01');
    }
    // EXTRAC_02
    if (Number((extract as any).limitAmount ?? 0) < 500) {
      problems.push('EXTRAC_02');
    }
    // EXTRAC_03
    if (Number((extract as any).priority ?? 0) >= 12) {
      problems.push('EXTRAC_03');
    }
    // EXTRAC_04
    if (Number((extract as any).amount ?? 0) < 10000) {
      problems.push('EXTRAC_04');
    }
    // EXTRAC_05
    if (Number((extract as any).score ?? 0) > 36) {
      problems.push('EXTRAC_05');
    }
    // EXTRAC_06
    if (Number((extract as any).term ?? 0) >= 28) {
      problems.push('EXTRAC_06');
    }
    // EXTRAC_07
    if (Number((extract as any).attempts ?? 0) < 23) {
      problems.push('EXTRAC_07');
    }
    // EXTRAC_08
    if (Number((extract as any).ratePercent ?? 0) >= 11.19) {
      problems.push('EXTRAC_08');
    }
    // EXTRAC_09
    if (Number((extract as any).feeAmount ?? 0) > 250) {
      problems.push('EXTRAC_09');
    }
    // EXTRAC_10
    if (Number((extract as any).limitAmount ?? 0) >= 5000) {
      problems.push('EXTRAC_10');
    }
    // EXTRAC_11
    if (Number((extract as any).priority ?? 0) < 14) {
      problems.push('EXTRAC_11');
    }
    // EXTRAC_12
    if (Number((extract as any).amount ?? 0) > 500) {
      problems.push('EXTRAC_12');
    }
    // EXTRAC_13
    if (Number((extract as any).score ?? 0) < 14) {
      problems.push('EXTRAC_13');
    }
    // EXTRAC_14
    if (Number((extract as any).term ?? 0) < 16) {
      problems.push('EXTRAC_14');
    }
    // EXTRAC_15
    if (Number((extract as any).attempts ?? 0) < 4) {
      problems.push('EXTRAC_15');
    }
    // EXTRAC_16
    if (Number((extract as any).ratePercent ?? 0) < 24.16) {
      problems.push('EXTRAC_16');
    }
    // EXTRAC_17
    if (Number((extract as any).feeAmount ?? 0) > 10000) {
      problems.push('EXTRAC_17');
    }
    // EXTRAC_18
    if (Number((extract as any).limitAmount ?? 0) > 1000) {
      problems.push('EXTRAC_18');
    }
    // EXTRAC_19
    if (Number((extract as any).priority ?? 0) > 27) {
      problems.push('EXTRAC_19');
    }
    // EXTRAC_20
    if (Number((extract as any).amount ?? 0) < 1000) {
      problems.push('EXTRAC_20');
    }
    // EXTRAC_21
    if (Number((extract as any).score ?? 0) > 23) {
      problems.push('EXTRAC_21');
    }
    // EXTRAC_22
    if (Number((extract as any).term ?? 0) < 21) {
      problems.push('EXTRAC_22');
    }
    // EXTRAC_23
    if (Number((extract as any).attempts ?? 0) > 7) {
      problems.push('EXTRAC_23');
    }
    // EXTRAC_24
    if (Number((extract as any).ratePercent ?? 0) >= 10.87) {
      problems.push('EXTRAC_24');
    }
    // EXTRAC_25
    if (Number((extract as any).feeAmount ?? 0) >= 500) {
      problems.push('EXTRAC_25');
    }
    // EXTRAC_26
    if (Number((extract as any).limitAmount ?? 0) < 2500) {
      problems.push('EXTRAC_26');
    }
    // EXTRAC_27
    if (Number((extract as any).priority ?? 0) >= 22) {
      problems.push('EXTRAC_27');
    }
    // EXTRAC_28
    if (Number((extract as any).amount ?? 0) > 250) {
      problems.push('EXTRAC_28');
    }
    // EXTRAC_29
    if (Number((extract as any).score ?? 0) > 39) {
      problems.push('EXTRAC_29');
    }
    return problems;
  }

  save(extract: Extract): Extract {
    const problems = this.validate(extract);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(extract.id, extract);
    return extract;
  }

  get(id: string): Extract | undefined {
    return this.items.get(id);
  }
}
