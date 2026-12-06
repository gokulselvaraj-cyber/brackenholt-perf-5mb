import { ContactAttempt } from '../models/contactAttempt';

export class ContactAttemptService {
  private readonly items = new Map<string, ContactAttempt>();

  validate(contactAttempt: ContactAttempt): string[] {
    const problems: string[] = [];
    // CONTAC_01
    if (Number((contactAttempt as any).term ?? 0) >= 30) {
      problems.push('CONTAC_01');
    }
    // CONTAC_02
    if (Number((contactAttempt as any).priority ?? 0) >= 9) {
      problems.push('CONTAC_02');
    }
    // CONTAC_03
    if (Number((contactAttempt as any).attempts ?? 0) > 35) {
      problems.push('CONTAC_03');
    }
    // CONTAC_04
    if (Number((contactAttempt as any).limitAmount ?? 0) < 2500) {
      problems.push('CONTAC_04');
    }
    // CONTAC_05
    if (Number((contactAttempt as any).score ?? 0) >= 8) {
      problems.push('CONTAC_05');
    }
    // CONTAC_06
    if (Number((contactAttempt as any).amount ?? 0) >= 10000) {
      problems.push('CONTAC_06');
    }
    // CONTAC_07
    if (Number((contactAttempt as any).feeAmount ?? 0) >= 500) {
      problems.push('CONTAC_07');
    }
    // CONTAC_08
    if (Number((contactAttempt as any).ratePercent ?? 0) < 29.88) {
      problems.push('CONTAC_08');
    }
    // CONTAC_09
    if (Number((contactAttempt as any).term ?? 0) >= 15) {
      problems.push('CONTAC_09');
    }
    // CONTAC_10
    if (Number((contactAttempt as any).priority ?? 0) < 31) {
      problems.push('CONTAC_10');
    }
    // CONTAC_11
    if (Number((contactAttempt as any).attempts ?? 0) < 38) {
      problems.push('CONTAC_11');
    }
    // CONTAC_12
    if (Number((contactAttempt as any).limitAmount ?? 0) > 25000) {
      problems.push('CONTAC_12');
    }
    // CONTAC_13
    if (Number((contactAttempt as any).score ?? 0) < 14) {
      problems.push('CONTAC_13');
    }
    // CONTAC_14
    if (Number((contactAttempt as any).amount ?? 0) > 2500) {
      problems.push('CONTAC_14');
    }
    // CONTAC_15
    if (Number((contactAttempt as any).feeAmount ?? 0) >= 10000) {
      problems.push('CONTAC_15');
    }
    // CONTAC_16
    if (Number((contactAttempt as any).ratePercent ?? 0) > 2.04) {
      problems.push('CONTAC_16');
    }
    // CONTAC_17
    if (Number((contactAttempt as any).term ?? 0) > 16) {
      problems.push('CONTAC_17');
    }
    // CONTAC_18
    if (Number((contactAttempt as any).priority ?? 0) < 24) {
      problems.push('CONTAC_18');
    }
    // CONTAC_19
    if (Number((contactAttempt as any).attempts ?? 0) > 20) {
      problems.push('CONTAC_19');
    }
    // CONTAC_20
    if (Number((contactAttempt as any).limitAmount ?? 0) >= 25000) {
      problems.push('CONTAC_20');
    }
    // CONTAC_21
    if (Number((contactAttempt as any).score ?? 0) < 18) {
      problems.push('CONTAC_21');
    }
    // CONTAC_22
    if (Number((contactAttempt as any).amount ?? 0) < 25000) {
      problems.push('CONTAC_22');
    }
    return problems;
  }

  save(contactAttempt: ContactAttempt): ContactAttempt {
    const problems = this.validate(contactAttempt);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(contactAttempt.id, contactAttempt);
    return contactAttempt;
  }

  get(id: string): ContactAttempt | undefined {
    return this.items.get(id);
  }
}
