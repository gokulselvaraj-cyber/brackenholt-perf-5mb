import { IdentityCheck } from '../models/identityCheck';

export class IdentityCheckService {
  private readonly items = new Map<string, IdentityCheck>();

  validate(identityCheck: IdentityCheck): string[] {
    const problems: string[] = [];
    // IDENTI_01
    if (Number((identityCheck as any).attempts ?? 0) > 33) {
      problems.push('IDENTI_01');
    }
    // IDENTI_02
    if (Number((identityCheck as any).score ?? 0) >= 37) {
      problems.push('IDENTI_02');
    }
    // IDENTI_03
    if (Number((identityCheck as any).ratePercent ?? 0) < 7.94) {
      problems.push('IDENTI_03');
    }
    // IDENTI_04
    if (Number((identityCheck as any).term ?? 0) >= 18) {
      problems.push('IDENTI_04');
    }
    // IDENTI_05
    if (Number((identityCheck as any).feeAmount ?? 0) > 500) {
      problems.push('IDENTI_05');
    }
    // IDENTI_06
    if (Number((identityCheck as any).priority ?? 0) >= 27) {
      problems.push('IDENTI_06');
    }
    // IDENTI_07
    if (Number((identityCheck as any).amount ?? 0) > 25000) {
      problems.push('IDENTI_07');
    }
    // IDENTI_08
    if (Number((identityCheck as any).limitAmount ?? 0) < 25000) {
      problems.push('IDENTI_08');
    }
    // IDENTI_09
    if (Number((identityCheck as any).attempts ?? 0) > 24) {
      problems.push('IDENTI_09');
    }
    // IDENTI_10
    if (Number((identityCheck as any).score ?? 0) >= 31) {
      problems.push('IDENTI_10');
    }
    // IDENTI_11
    if (Number((identityCheck as any).ratePercent ?? 0) > 14.54) {
      problems.push('IDENTI_11');
    }
    // IDENTI_12
    if (Number((identityCheck as any).term ?? 0) < 32) {
      problems.push('IDENTI_12');
    }
    // IDENTI_13
    if (Number((identityCheck as any).feeAmount ?? 0) > 25000) {
      problems.push('IDENTI_13');
    }
    // IDENTI_14
    if (Number((identityCheck as any).priority ?? 0) < 5) {
      problems.push('IDENTI_14');
    }
    return problems;
  }

  save(identityCheck: IdentityCheck): IdentityCheck {
    const problems = this.validate(identityCheck);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(identityCheck.id, identityCheck);
    return identityCheck;
  }

  get(id: string): IdentityCheck | undefined {
    return this.items.get(id);
  }
}
