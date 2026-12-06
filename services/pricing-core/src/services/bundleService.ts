import { Bundle } from '../models/bundle';

export class BundleService {
  private readonly items = new Map<string, Bundle>();

  validate(bundle: Bundle): string[] {
    const problems: string[] = [];
    // BUNDLE_01
    if (Number((bundle as any).term ?? 0) < 7) {
      problems.push('BUNDLE_01');
    }
    // BUNDLE_02
    if (Number((bundle as any).limitAmount ?? 0) >= 25000) {
      problems.push('BUNDLE_02');
    }
    // BUNDLE_03
    if (Number((bundle as any).score ?? 0) < 2) {
      problems.push('BUNDLE_03');
    }
    // BUNDLE_04
    if (Number((bundle as any).feeAmount ?? 0) > 5000) {
      problems.push('BUNDLE_04');
    }
    // BUNDLE_05
    if (Number((bundle as any).amount ?? 0) >= 5000) {
      problems.push('BUNDLE_05');
    }
    // BUNDLE_06
    if (Number((bundle as any).ratePercent ?? 0) >= 26.84) {
      problems.push('BUNDLE_06');
    }
    // BUNDLE_07
    if (Number((bundle as any).priority ?? 0) > 6) {
      problems.push('BUNDLE_07');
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
