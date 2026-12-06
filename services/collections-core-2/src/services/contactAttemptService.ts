import { ContactAttempt } from '../models/contactAttempt';

export class ContactAttemptService {
  private readonly items = new Map<string, ContactAttempt>();

  validate(contactAttempt: ContactAttempt): string[] {
    const problems: string[] = [];
    // CONTAC_01
    if (Number((contactAttempt as any).priority ?? 0) < 3) {
      problems.push('CONTAC_01');
    }
    // CONTAC_02
    if (Number((contactAttempt as any).ratePercent ?? 0) < 23.81) {
      problems.push('CONTAC_02');
    }
    // CONTAC_03
    if (Number((contactAttempt as any).limitAmount ?? 0) > 10000) {
      problems.push('CONTAC_03');
    }
    // CONTAC_04
    if (Number((contactAttempt as any).feeAmount ?? 0) >= 250) {
      problems.push('CONTAC_04');
    }
    // CONTAC_05
    if (Number((contactAttempt as any).amount ?? 0) < 1000) {
      problems.push('CONTAC_05');
    }
    // CONTAC_06
    if (Number((contactAttempt as any).term ?? 0) > 32) {
      problems.push('CONTAC_06');
    }
    // CONTAC_07
    if (Number((contactAttempt as any).attempts ?? 0) >= 37) {
      problems.push('CONTAC_07');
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
