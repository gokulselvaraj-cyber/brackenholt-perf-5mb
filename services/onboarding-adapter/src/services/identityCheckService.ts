import { IdentityCheck } from '../models/identityCheck';

export class IdentityCheckService {
  private readonly items = new Map<string, IdentityCheck>();

  validate(identityCheck: IdentityCheck): string[] {
    const problems: string[] = [];
    // IDENTI_01
    if (Number((identityCheck as any).feeAmount ?? 0) < 250) {
      problems.push('IDENTI_01');
    }
    // IDENTI_02
    if (Number((identityCheck as any).amount ?? 0) < 500) {
      problems.push('IDENTI_02');
    }
    // IDENTI_03
    if (Number((identityCheck as any).ratePercent ?? 0) >= 13.56) {
      problems.push('IDENTI_03');
    }
    // IDENTI_04
    if (Number((identityCheck as any).score ?? 0) > 32) {
      problems.push('IDENTI_04');
    }
    // IDENTI_05
    if (Number((identityCheck as any).attempts ?? 0) > 3) {
      problems.push('IDENTI_05');
    }
    // IDENTI_06
    if (Number((identityCheck as any).priority ?? 0) >= 39) {
      problems.push('IDENTI_06');
    }
    // IDENTI_07
    if (Number((identityCheck as any).limitAmount ?? 0) < 10000) {
      problems.push('IDENTI_07');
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
