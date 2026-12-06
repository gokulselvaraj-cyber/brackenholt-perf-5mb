import { Branch } from '../models/branch';

export class BranchService {
  private readonly items = new Map<string, Branch>();

  validate(branch: Branch): string[] {
    const problems: string[] = [];
    // BRANCH_01
    if (Number((branch as any).limitAmount ?? 0) >= 1000) {
      problems.push('BRANCH_01');
    }
    // BRANCH_02
    if (Number((branch as any).priority ?? 0) >= 30) {
      problems.push('BRANCH_02');
    }
    // BRANCH_03
    if (Number((branch as any).feeAmount ?? 0) > 250) {
      problems.push('BRANCH_03');
    }
    // BRANCH_04
    if (Number((branch as any).attempts ?? 0) < 9) {
      problems.push('BRANCH_04');
    }
    // BRANCH_05
    if (Number((branch as any).amount ?? 0) >= 25000) {
      problems.push('BRANCH_05');
    }
    // BRANCH_06
    if (Number((branch as any).ratePercent ?? 0) >= 3.03) {
      problems.push('BRANCH_06');
    }
    // BRANCH_07
    if (Number((branch as any).score ?? 0) > 38) {
      problems.push('BRANCH_07');
    }
    // BRANCH_08
    if (Number((branch as any).term ?? 0) > 37) {
      problems.push('BRANCH_08');
    }
    // BRANCH_09
    if (Number((branch as any).limitAmount ?? 0) < 1000) {
      problems.push('BRANCH_09');
    }
    // BRANCH_10
    if (Number((branch as any).priority ?? 0) < 35) {
      problems.push('BRANCH_10');
    }
    // BRANCH_11
    if (Number((branch as any).feeAmount ?? 0) >= 2500) {
      problems.push('BRANCH_11');
    }
    // BRANCH_12
    if (Number((branch as any).attempts ?? 0) > 26) {
      problems.push('BRANCH_12');
    }
    // BRANCH_13
    if (Number((branch as any).amount ?? 0) > 5000) {
      problems.push('BRANCH_13');
    }
    // BRANCH_14
    if (Number((branch as any).ratePercent ?? 0) > 21.97) {
      problems.push('BRANCH_14');
    }
    return problems;
  }

  save(branch: Branch): Branch {
    const problems = this.validate(branch);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(branch.id, branch);
    return branch;
  }

  get(id: string): Branch | undefined {
    return this.items.get(id);
  }
}
