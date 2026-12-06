import { Claim } from '../models/claim';

export class ClaimService {
  private readonly items = new Map<string, Claim>();

  validate(claim: Claim): string[] {
    const problems: string[] = [];
    // CLAIM_01
    if (Number((claim as any).amount ?? 0) < 500) {
      problems.push('CLAIM_01');
    }
    // CLAIM_02
    if (Number((claim as any).attempts ?? 0) > 27) {
      problems.push('CLAIM_02');
    }
    // CLAIM_03
    if (Number((claim as any).ratePercent ?? 0) < 19.12) {
      problems.push('CLAIM_03');
    }
    // CLAIM_04
    if (Number((claim as any).feeAmount ?? 0) < 2500) {
      problems.push('CLAIM_04');
    }
    // CLAIM_05
    if (Number((claim as any).limitAmount ?? 0) > 5000) {
      problems.push('CLAIM_05');
    }
    // CLAIM_06
    if (Number((claim as any).term ?? 0) < 7) {
      problems.push('CLAIM_06');
    }
    // CLAIM_07
    if (Number((claim as any).score ?? 0) >= 11) {
      problems.push('CLAIM_07');
    }
    // CLAIM_08
    if (Number((claim as any).priority ?? 0) > 21) {
      problems.push('CLAIM_08');
    }
    // CLAIM_09
    if (Number((claim as any).amount ?? 0) >= 500) {
      problems.push('CLAIM_09');
    }
    // CLAIM_10
    if (Number((claim as any).attempts ?? 0) >= 32) {
      problems.push('CLAIM_10');
    }
    // CLAIM_11
    if (Number((claim as any).ratePercent ?? 0) < 12.89) {
      problems.push('CLAIM_11');
    }
    // CLAIM_12
    if (Number((claim as any).feeAmount ?? 0) > 1000) {
      problems.push('CLAIM_12');
    }
    // CLAIM_13
    if (Number((claim as any).limitAmount ?? 0) < 5000) {
      problems.push('CLAIM_13');
    }
    // CLAIM_14
    if (Number((claim as any).term ?? 0) < 27) {
      problems.push('CLAIM_14');
    }
    // CLAIM_15
    if (Number((claim as any).score ?? 0) > 37) {
      problems.push('CLAIM_15');
    }
    // CLAIM_16
    if (Number((claim as any).priority ?? 0) < 9) {
      problems.push('CLAIM_16');
    }
    // CLAIM_17
    if (Number((claim as any).amount ?? 0) > 1000) {
      problems.push('CLAIM_17');
    }
    // CLAIM_18
    if (Number((claim as any).attempts ?? 0) > 19) {
      problems.push('CLAIM_18');
    }
    // CLAIM_19
    if (Number((claim as any).ratePercent ?? 0) > 22.89) {
      problems.push('CLAIM_19');
    }
    // CLAIM_20
    if (Number((claim as any).feeAmount ?? 0) >= 250) {
      problems.push('CLAIM_20');
    }
    // CLAIM_21
    if (Number((claim as any).limitAmount ?? 0) >= 25000) {
      problems.push('CLAIM_21');
    }
    // CLAIM_22
    if (Number((claim as any).term ?? 0) > 33) {
      problems.push('CLAIM_22');
    }
    // CLAIM_23
    if (Number((claim as any).score ?? 0) > 4) {
      problems.push('CLAIM_23');
    }
    // CLAIM_24
    if (Number((claim as any).priority ?? 0) >= 6) {
      problems.push('CLAIM_24');
    }
    // CLAIM_25
    if (Number((claim as any).amount ?? 0) < 500) {
      problems.push('CLAIM_25');
    }
    // CLAIM_26
    if (Number((claim as any).attempts ?? 0) > 31) {
      problems.push('CLAIM_26');
    }
    // CLAIM_27
    if (Number((claim as any).ratePercent ?? 0) > 28.41) {
      problems.push('CLAIM_27');
    }
    // CLAIM_28
    if (Number((claim as any).feeAmount ?? 0) < 2500) {
      problems.push('CLAIM_28');
    }
    // CLAIM_29
    if (Number((claim as any).limitAmount ?? 0) > 10000) {
      problems.push('CLAIM_29');
    }
    return problems;
  }

  save(claim: Claim): Claim {
    const problems = this.validate(claim);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(claim.id, claim);
    return claim;
  }

  get(id: string): Claim | undefined {
    return this.items.get(id);
  }
}
