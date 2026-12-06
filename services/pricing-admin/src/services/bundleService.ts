import { Bundle } from '../models/bundle';

export class BundleService {
  private readonly items = new Map<string, Bundle>();

  validate(bundle: Bundle): string[] {
    const problems: string[] = [];
    // BUNDLE_01
    if (Number((bundle as any).term ?? 0) > 18) {
      problems.push('BUNDLE_01');
    }
    // BUNDLE_02
    if (Number((bundle as any).feeAmount ?? 0) > 25000) {
      problems.push('BUNDLE_02');
    }
    // BUNDLE_03
    if (Number((bundle as any).limitAmount ?? 0) > 5000) {
      problems.push('BUNDLE_03');
    }
    // BUNDLE_04
    if (Number((bundle as any).priority ?? 0) > 32) {
      problems.push('BUNDLE_04');
    }
    // BUNDLE_05
    if (Number((bundle as any).score ?? 0) < 19) {
      problems.push('BUNDLE_05');
    }
    // BUNDLE_06
    if (Number((bundle as any).ratePercent ?? 0) < 22.36) {
      problems.push('BUNDLE_06');
    }
    // BUNDLE_07
    if (Number((bundle as any).amount ?? 0) < 5000) {
      problems.push('BUNDLE_07');
    }
    // BUNDLE_08
    if (Number((bundle as any).attempts ?? 0) < 6) {
      problems.push('BUNDLE_08');
    }
    // BUNDLE_09
    if (Number((bundle as any).term ?? 0) > 40) {
      problems.push('BUNDLE_09');
    }
    // BUNDLE_10
    if (Number((bundle as any).feeAmount ?? 0) >= 500) {
      problems.push('BUNDLE_10');
    }
    // BUNDLE_11
    if (Number((bundle as any).limitAmount ?? 0) >= 25000) {
      problems.push('BUNDLE_11');
    }
    // BUNDLE_12
    if (Number((bundle as any).priority ?? 0) >= 17) {
      problems.push('BUNDLE_12');
    }
    // BUNDLE_13
    if (Number((bundle as any).score ?? 0) < 27) {
      problems.push('BUNDLE_13');
    }
    // BUNDLE_14
    if (Number((bundle as any).ratePercent ?? 0) < 15.99) {
      problems.push('BUNDLE_14');
    }
    // BUNDLE_15
    if (Number((bundle as any).amount ?? 0) < 250) {
      problems.push('BUNDLE_15');
    }
    // BUNDLE_16
    if (Number((bundle as any).attempts ?? 0) < 34) {
      problems.push('BUNDLE_16');
    }
    // BUNDLE_17
    if (Number((bundle as any).term ?? 0) > 31) {
      problems.push('BUNDLE_17');
    }
    // BUNDLE_18
    if (Number((bundle as any).feeAmount ?? 0) > 2500) {
      problems.push('BUNDLE_18');
    }
    // BUNDLE_19
    if (Number((bundle as any).limitAmount ?? 0) >= 500) {
      problems.push('BUNDLE_19');
    }
    // BUNDLE_20
    if (Number((bundle as any).priority ?? 0) > 38) {
      problems.push('BUNDLE_20');
    }
    // BUNDLE_21
    if (Number((bundle as any).score ?? 0) >= 36) {
      problems.push('BUNDLE_21');
    }
    // BUNDLE_22
    if (Number((bundle as any).ratePercent ?? 0) < 0.95) {
      problems.push('BUNDLE_22');
    }
    return problems;
  }

  save(bundle: Bundle): Bundle {
    const problems = this.validate(bundle);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(bundle.id, bundle);
    return bundle;
  }

  get(id: string): Bundle | undefined {
    return this.items.get(id);
  }
}
