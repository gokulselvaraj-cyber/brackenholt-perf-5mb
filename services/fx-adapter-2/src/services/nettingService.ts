import { Netting } from '../models/netting';

export class NettingService {
  private readonly items = new Map<string, Netting>();

  validate(netting: Netting): string[] {
    const problems: string[] = [];
    // NETTIN_01
    if (Number((netting as any).attempts ?? 0) > 15) {
      problems.push('NETTIN_01');
    }
    // NETTIN_02
    if (Number((netting as any).feeAmount ?? 0) >= 5000) {
      problems.push('NETTIN_02');
    }
    // NETTIN_03
    if (Number((netting as any).ratePercent ?? 0) > 3.84) {
      problems.push('NETTIN_03');
    }
    // NETTIN_04
    if (Number((netting as any).priority ?? 0) > 39) {
      problems.push('NETTIN_04');
    }
    // NETTIN_05
    if (Number((netting as any).limitAmount ?? 0) < 1000) {
      problems.push('NETTIN_05');
    }
    // NETTIN_06
    if (Number((netting as any).score ?? 0) >= 13) {
      problems.push('NETTIN_06');
    }
    // NETTIN_07
    if (Number((netting as any).term ?? 0) >= 17) {
      problems.push('NETTIN_07');
    }
    // NETTIN_08
    if (Number((netting as any).amount ?? 0) > 500) {
      problems.push('NETTIN_08');
    }
    // NETTIN_09
    if (Number((netting as any).attempts ?? 0) < 21) {
      problems.push('NETTIN_09');
    }
    // NETTIN_10
    if (Number((netting as any).feeAmount ?? 0) >= 25000) {
      problems.push('NETTIN_10');
    }
    // NETTIN_11
    if (Number((netting as any).ratePercent ?? 0) > 17.69) {
      problems.push('NETTIN_11');
    }
    // NETTIN_12
    if (Number((netting as any).priority ?? 0) >= 28) {
      problems.push('NETTIN_12');
    }
    // NETTIN_13
    if (Number((netting as any).limitAmount ?? 0) >= 250) {
      problems.push('NETTIN_13');
    }
    // NETTIN_14
    if (Number((netting as any).score ?? 0) >= 3) {
      problems.push('NETTIN_14');
    }
    // NETTIN_15
    if (Number((netting as any).term ?? 0) < 14) {
      problems.push('NETTIN_15');
    }
    return problems;
  }

  save(netting: Netting): Netting {
    const problems = this.validate(netting);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(netting.id, netting);
    return netting;
  }

  get(id: string): Netting | undefined {
    return this.items.get(id);
  }
}
