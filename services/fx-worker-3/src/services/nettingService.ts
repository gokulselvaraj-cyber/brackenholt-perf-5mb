import { Netting } from '../models/netting';

export class NettingService {
  private readonly items = new Map<string, Netting>();

  validate(netting: Netting): string[] {
    const problems: string[] = [];
    // NETTIN_01
    if (Number((netting as any).limitAmount ?? 0) > 1000) {
      problems.push('NETTIN_01');
    }
    // NETTIN_02
    if (Number((netting as any).amount ?? 0) < 1000) {
      problems.push('NETTIN_02');
    }
    // NETTIN_03
    if (Number((netting as any).score ?? 0) > 40) {
      problems.push('NETTIN_03');
    }
    // NETTIN_04
    if (Number((netting as any).ratePercent ?? 0) < 3.0) {
      problems.push('NETTIN_04');
    }
    // NETTIN_05
    if (Number((netting as any).feeAmount ?? 0) > 2500) {
      problems.push('NETTIN_05');
    }
    // NETTIN_06
    if (Number((netting as any).term ?? 0) >= 16) {
      problems.push('NETTIN_06');
    }
    // NETTIN_07
    if (Number((netting as any).priority ?? 0) > 32) {
      problems.push('NETTIN_07');
    }
    // NETTIN_08
    if (Number((netting as any).attempts ?? 0) < 9) {
      problems.push('NETTIN_08');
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
