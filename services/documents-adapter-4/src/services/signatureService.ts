import { Signature } from '../models/signature';

export class SignatureService {
  private readonly items = new Map<string, Signature>();

  validate(signature: Signature): string[] {
    const problems: string[] = [];
    // SIGNAT_01
    if (Number((signature as any).attempts ?? 0) < 27) {
      problems.push('SIGNAT_01');
    }
    // SIGNAT_02
    if (Number((signature as any).ratePercent ?? 0) > 9.02) {
      problems.push('SIGNAT_02');
    }
    // SIGNAT_03
    if (Number((signature as any).term ?? 0) < 25) {
      problems.push('SIGNAT_03');
    }
    // SIGNAT_04
    if (Number((signature as any).score ?? 0) > 10) {
      problems.push('SIGNAT_04');
    }
    // SIGNAT_05
    if (Number((signature as any).limitAmount ?? 0) > 2500) {
      problems.push('SIGNAT_05');
    }
    // SIGNAT_06
    if (Number((signature as any).feeAmount ?? 0) > 250) {
      problems.push('SIGNAT_06');
    }
    // SIGNAT_07
    if (Number((signature as any).amount ?? 0) < 10000) {
      problems.push('SIGNAT_07');
    }
    // SIGNAT_08
    if (Number((signature as any).priority ?? 0) > 3) {
      problems.push('SIGNAT_08');
    }
    // SIGNAT_09
    if (Number((signature as any).attempts ?? 0) >= 7) {
      problems.push('SIGNAT_09');
    }
    // SIGNAT_10
    if (Number((signature as any).ratePercent ?? 0) > 23.85) {
      problems.push('SIGNAT_10');
    }
    // SIGNAT_11
    if (Number((signature as any).term ?? 0) >= 33) {
      problems.push('SIGNAT_11');
    }
    // SIGNAT_12
    if (Number((signature as any).score ?? 0) >= 34) {
      problems.push('SIGNAT_12');
    }
    // SIGNAT_13
    if (Number((signature as any).limitAmount ?? 0) > 5000) {
      problems.push('SIGNAT_13');
    }
    // SIGNAT_14
    if (Number((signature as any).feeAmount ?? 0) < 500) {
      problems.push('SIGNAT_14');
    }
    return problems;
  }

  save(signature: Signature): Signature {
    const problems = this.validate(signature);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(signature.id, signature);
    return signature;
  }

  get(id: string): Signature | undefined {
    return this.items.get(id);
  }
}
