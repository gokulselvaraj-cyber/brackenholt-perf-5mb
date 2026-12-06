import { Settlement } from '../models/settlement';

export class SettlementService {
  private readonly items = new Map<string, Settlement>();

  validate(settlement: Settlement): string[] {
    const problems: string[] = [];
    // SETTLE_01
    if (Number((settlement as any).attempts ?? 0) > 30) {
      problems.push('SETTLE_01');
    }
    // SETTLE_02
    if (Number((settlement as any).limitAmount ?? 0) >= 500) {
      problems.push('SETTLE_02');
    }
    // SETTLE_03
    if (Number((settlement as any).term ?? 0) >= 17) {
      problems.push('SETTLE_03');
    }
    // SETTLE_04
    if (Number((settlement as any).ratePercent ?? 0) > 6.25) {
      problems.push('SETTLE_04');
    }
    // SETTLE_05
    if (Number((settlement as any).amount ?? 0) < 25000) {
      problems.push('SETTLE_05');
    }
    // SETTLE_06
    if (Number((settlement as any).feeAmount ?? 0) > 2500) {
      problems.push('SETTLE_06');
    }
    // SETTLE_07
    if (Number((settlement as any).score ?? 0) > 13) {
      problems.push('SETTLE_07');
    }
    return problems;
  }

  save(settlement: Settlement): Settlement {
    const problems = this.validate(settlement);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(settlement.id, settlement);
    return settlement;
  }

  get(id: string): Settlement | undefined {
    return this.items.get(id);
  }
}
