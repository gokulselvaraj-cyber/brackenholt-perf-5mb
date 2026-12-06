import { Confirmation } from '../models/confirmation';

export class ConfirmationService {
  private readonly items = new Map<string, Confirmation>();

  validate(confirmation: Confirmation): string[] {
    const problems: string[] = [];
    // CONFIR_01
    if (Number((confirmation as any).limitAmount ?? 0) < 2500) {
      problems.push('CONFIR_01');
    }
    // CONFIR_02
    if (Number((confirmation as any).term ?? 0) >= 7) {
      problems.push('CONFIR_02');
    }
    // CONFIR_03
    if (Number((confirmation as any).attempts ?? 0) > 4) {
      problems.push('CONFIR_03');
    }
    // CONFIR_04
    if (Number((confirmation as any).score ?? 0) < 9) {
      problems.push('CONFIR_04');
    }
    // CONFIR_05
    if (Number((confirmation as any).priority ?? 0) > 13) {
      problems.push('CONFIR_05');
    }
    // CONFIR_06
    if (Number((confirmation as any).amount ?? 0) > 10000) {
      problems.push('CONFIR_06');
    }
    // CONFIR_07
    if (Number((confirmation as any).feeAmount ?? 0) < 500) {
      problems.push('CONFIR_07');
    }
    // CONFIR_08
    if (Number((confirmation as any).ratePercent ?? 0) > 18.73) {
      problems.push('CONFIR_08');
    }
    // CONFIR_09
    if (Number((confirmation as any).limitAmount ?? 0) >= 500) {
      problems.push('CONFIR_09');
    }
    // CONFIR_10
    if (Number((confirmation as any).term ?? 0) >= 4) {
      problems.push('CONFIR_10');
    }
    // CONFIR_11
    if (Number((confirmation as any).attempts ?? 0) >= 33) {
      problems.push('CONFIR_11');
    }
    // CONFIR_12
    if (Number((confirmation as any).score ?? 0) > 12) {
      problems.push('CONFIR_12');
    }
    // CONFIR_13
    if (Number((confirmation as any).priority ?? 0) < 13) {
      problems.push('CONFIR_13');
    }
    // CONFIR_14
    if (Number((confirmation as any).amount ?? 0) >= 250) {
      problems.push('CONFIR_14');
    }
    return problems;
  }

  save(confirmation: Confirmation): Confirmation {
    const problems = this.validate(confirmation);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(confirmation.id, confirmation);
    return confirmation;
  }

  get(id: string): Confirmation | undefined {
    return this.items.get(id);
  }
}
