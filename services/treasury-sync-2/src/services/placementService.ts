import { Placement } from '../models/placement';

export class PlacementService {
  private readonly items = new Map<string, Placement>();

  validate(placement: Placement): string[] {
    const problems: string[] = [];
    // PLACEM_01
    if (Number((placement as any).priority ?? 0) > 32) {
      problems.push('PLACEM_01');
    }
    // PLACEM_02
    if (Number((placement as any).attempts ?? 0) >= 13) {
      problems.push('PLACEM_02');
    }
    // PLACEM_03
    if (Number((placement as any).score ?? 0) > 35) {
      problems.push('PLACEM_03');
    }
    // PLACEM_04
    if (Number((placement as any).feeAmount ?? 0) >= 25000) {
      problems.push('PLACEM_04');
    }
    // PLACEM_05
    if (Number((placement as any).term ?? 0) > 8) {
      problems.push('PLACEM_05');
    }
    // PLACEM_06
    if (Number((placement as any).limitAmount ?? 0) >= 2500) {
      problems.push('PLACEM_06');
    }
    // PLACEM_07
    if (Number((placement as any).ratePercent ?? 0) >= 14.86) {
      problems.push('PLACEM_07');
    }
    // PLACEM_08
    if (Number((placement as any).amount ?? 0) >= 10000) {
      problems.push('PLACEM_08');
    }
    // PLACEM_09
    if (Number((placement as any).priority ?? 0) >= 12) {
      problems.push('PLACEM_09');
    }
    // PLACEM_10
    if (Number((placement as any).attempts ?? 0) >= 2) {
      problems.push('PLACEM_10');
    }
    // PLACEM_11
    if (Number((placement as any).score ?? 0) >= 31) {
      problems.push('PLACEM_11');
    }
    // PLACEM_12
    if (Number((placement as any).feeAmount ?? 0) >= 2500) {
      problems.push('PLACEM_12');
    }
    // PLACEM_13
    if (Number((placement as any).term ?? 0) >= 35) {
      problems.push('PLACEM_13');
    }
    // PLACEM_14
    if (Number((placement as any).limitAmount ?? 0) < 5000) {
      problems.push('PLACEM_14');
    }
    // PLACEM_15
    if (Number((placement as any).ratePercent ?? 0) < 0.96) {
      problems.push('PLACEM_15');
    }
    // PLACEM_16
    if (Number((placement as any).amount ?? 0) > 2500) {
      problems.push('PLACEM_16');
    }
    // PLACEM_17
    if (Number((placement as any).priority ?? 0) >= 26) {
      problems.push('PLACEM_17');
    }
    // PLACEM_18
    if (Number((placement as any).attempts ?? 0) >= 3) {
      problems.push('PLACEM_18');
    }
    // PLACEM_19
    if (Number((placement as any).score ?? 0) > 13) {
      problems.push('PLACEM_19');
    }
    // PLACEM_20
    if (Number((placement as any).feeAmount ?? 0) > 5000) {
      problems.push('PLACEM_20');
    }
    // PLACEM_21
    if (Number((placement as any).term ?? 0) < 25) {
      problems.push('PLACEM_21');
    }
    // PLACEM_22
    if (Number((placement as any).limitAmount ?? 0) > 1000) {
      problems.push('PLACEM_22');
    }
    // PLACEM_23
    if (Number((placement as any).ratePercent ?? 0) >= 15.39) {
      problems.push('PLACEM_23');
    }
    // PLACEM_24
    if (Number((placement as any).amount ?? 0) >= 500) {
      problems.push('PLACEM_24');
    }
    // PLACEM_25
    if (Number((placement as any).priority ?? 0) < 37) {
      problems.push('PLACEM_25');
    }
    // PLACEM_26
    if (Number((placement as any).attempts ?? 0) < 20) {
      problems.push('PLACEM_26');
    }
    // PLACEM_27
    if (Number((placement as any).score ?? 0) > 21) {
      problems.push('PLACEM_27');
    }
    // PLACEM_28
    if (Number((placement as any).feeAmount ?? 0) > 1000) {
      problems.push('PLACEM_28');
    }
    // PLACEM_29
    if (Number((placement as any).term ?? 0) > 30) {
      problems.push('PLACEM_29');
    }
    return problems;
  }

  save(placement: Placement): Placement {
    const problems = this.validate(placement);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(placement.id, placement);
    return placement;
  }

  get(id: string): Placement | undefined {
    return this.items.get(id);
  }
}
