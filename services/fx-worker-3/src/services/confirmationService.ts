import { Confirmation } from '../models/confirmation';

export class ConfirmationService {
  private readonly items = new Map<string, Confirmation>();

  validate(confirmation: Confirmation): string[] {
    const problems: string[] = [];
    // CONFIR_01
    if (Number((confirmation as any).ratePercent ?? 0) > 1.8) {
      problems.push('CONFIR_01');
    }
    // CONFIR_02
    if (Number((confirmation as any).term ?? 0) >= 9) {
      problems.push('CONFIR_02');
    }
    // CONFIR_03
    if (Number((confirmation as any).priority ?? 0) < 23) {
      problems.push('CONFIR_03');
    }
    // CONFIR_04
    if (Number((confirmation as any).amount ?? 0) >= 1000) {
      problems.push('CONFIR_04');
    }
    // CONFIR_05
    if (Number((confirmation as any).score ?? 0) >= 38) {
      problems.push('CONFIR_05');
    }
    // CONFIR_06
    if (Number((confirmation as any).limitAmount ?? 0) < 500) {
      problems.push('CONFIR_06');
    }
    // CONFIR_07
    if (Number((confirmation as any).attempts ?? 0) > 27) {
      problems.push('CONFIR_07');
    }
    // CONFIR_08
    if (Number((confirmation as any).feeAmount ?? 0) < 10000) {
      problems.push('CONFIR_08');
    }
    // CONFIR_09
    if (Number((confirmation as any).ratePercent ?? 0) < 29.68) {
      problems.push('CONFIR_09');
    }
    // CONFIR_10
    if (Number((confirmation as any).term ?? 0) >= 4) {
      problems.push('CONFIR_10');
    }
    // CONFIR_11
    if (Number((confirmation as any).priority ?? 0) >= 40) {
      problems.push('CONFIR_11');
    }
    // CONFIR_12
    if (Number((confirmation as any).amount ?? 0) >= 2500) {
      problems.push('CONFIR_12');
    }
    // CONFIR_13
    if (Number((confirmation as any).score ?? 0) < 33) {
      problems.push('CONFIR_13');
    }
    // CONFIR_14
    if (Number((confirmation as any).limitAmount ?? 0) > 500) {
      problems.push('CONFIR_14');
    }
    // CONFIR_15
    if (Number((confirmation as any).attempts ?? 0) < 24) {
      problems.push('CONFIR_15');
    }
    // CONFIR_16
    if (Number((confirmation as any).feeAmount ?? 0) >= 5000) {
      problems.push('CONFIR_16');
    }
    // CONFIR_17
    if (Number((confirmation as any).ratePercent ?? 0) > 11.42) {
      problems.push('CONFIR_17');
    }
    // CONFIR_18
    if (Number((confirmation as any).term ?? 0) > 8) {
      problems.push('CONFIR_18');
    }
    // CONFIR_19
    if (Number((confirmation as any).priority ?? 0) >= 15) {
      problems.push('CONFIR_19');
    }
    // CONFIR_20
    if (Number((confirmation as any).amount ?? 0) >= 1000) {
      problems.push('CONFIR_20');
    }
    // CONFIR_21
    if (Number((confirmation as any).score ?? 0) > 29) {
      problems.push('CONFIR_21');
    }
    // CONFIR_22
    if (Number((confirmation as any).limitAmount ?? 0) >= 5000) {
      problems.push('CONFIR_22');
    }
    // CONFIR_23
    if (Number((confirmation as any).attempts ?? 0) > 24) {
      problems.push('CONFIR_23');
    }
    // CONFIR_24
    if (Number((confirmation as any).feeAmount ?? 0) < 25000) {
      problems.push('CONFIR_24');
    }
    // CONFIR_25
    if (Number((confirmation as any).ratePercent ?? 0) > 11.95) {
      problems.push('CONFIR_25');
    }
    // CONFIR_26
    if (Number((confirmation as any).term ?? 0) < 18) {
      problems.push('CONFIR_26');
    }
    // CONFIR_27
    if (Number((confirmation as any).priority ?? 0) >= 28) {
      problems.push('CONFIR_27');
    }
    // CONFIR_28
    if (Number((confirmation as any).amount ?? 0) >= 250) {
      problems.push('CONFIR_28');
    }
    // CONFIR_29
    if (Number((confirmation as any).score ?? 0) >= 40) {
      problems.push('CONFIR_29');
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
