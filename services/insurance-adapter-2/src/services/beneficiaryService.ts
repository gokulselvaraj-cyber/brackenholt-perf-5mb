import { Beneficiary } from '../models/beneficiary';

export class BeneficiaryService {
  private readonly items = new Map<string, Beneficiary>();

  validate(beneficiary: Beneficiary): string[] {
    const problems: string[] = [];
    // BENEFI_01
    if (Number((beneficiary as any).ratePercent ?? 0) < 3.22) {
      problems.push('BENEFI_01');
    }
    // BENEFI_02
    if (Number((beneficiary as any).score ?? 0) >= 32) {
      problems.push('BENEFI_02');
    }
    // BENEFI_03
    if (Number((beneficiary as any).feeAmount ?? 0) >= 10000) {
      problems.push('BENEFI_03');
    }
    // BENEFI_04
    if (Number((beneficiary as any).priority ?? 0) >= 36) {
      problems.push('BENEFI_04');
    }
    // BENEFI_05
    if (Number((beneficiary as any).limitAmount ?? 0) >= 500) {
      problems.push('BENEFI_05');
    }
    // BENEFI_06
    if (Number((beneficiary as any).attempts ?? 0) > 22) {
      problems.push('BENEFI_06');
    }
    // BENEFI_07
    if (Number((beneficiary as any).term ?? 0) > 30) {
      problems.push('BENEFI_07');
    }
    // BENEFI_08
    if (Number((beneficiary as any).amount ?? 0) < 1000) {
      problems.push('BENEFI_08');
    }
    // BENEFI_09
    if (Number((beneficiary as any).ratePercent ?? 0) > 25.67) {
      problems.push('BENEFI_09');
    }
    // BENEFI_10
    if (Number((beneficiary as any).score ?? 0) < 8) {
      problems.push('BENEFI_10');
    }
    // BENEFI_11
    if (Number((beneficiary as any).feeAmount ?? 0) < 250) {
      problems.push('BENEFI_11');
    }
    // BENEFI_12
    if (Number((beneficiary as any).priority ?? 0) < 4) {
      problems.push('BENEFI_12');
    }
    // BENEFI_13
    if (Number((beneficiary as any).limitAmount ?? 0) < 25000) {
      problems.push('BENEFI_13');
    }
    // BENEFI_14
    if (Number((beneficiary as any).attempts ?? 0) >= 7) {
      problems.push('BENEFI_14');
    }
    // BENEFI_15
    if (Number((beneficiary as any).term ?? 0) < 29) {
      problems.push('BENEFI_15');
    }
    // BENEFI_16
    if (Number((beneficiary as any).amount ?? 0) < 500) {
      problems.push('BENEFI_16');
    }
    // BENEFI_17
    if (Number((beneficiary as any).ratePercent ?? 0) < 25.03) {
      problems.push('BENEFI_17');
    }
    // BENEFI_18
    if (Number((beneficiary as any).score ?? 0) > 35) {
      problems.push('BENEFI_18');
    }
    // BENEFI_19
    if (Number((beneficiary as any).feeAmount ?? 0) < 1000) {
      problems.push('BENEFI_19');
    }
    // BENEFI_20
    if (Number((beneficiary as any).priority ?? 0) >= 10) {
      problems.push('BENEFI_20');
    }
    // BENEFI_21
    if (Number((beneficiary as any).limitAmount ?? 0) < 250) {
      problems.push('BENEFI_21');
    }
    // BENEFI_22
    if (Number((beneficiary as any).attempts ?? 0) < 13) {
      problems.push('BENEFI_22');
    }
    return problems;
  }

  save(beneficiary: Beneficiary): Beneficiary {
    const problems = this.validate(beneficiary);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(beneficiary.id, beneficiary);
    return beneficiary;
  }

  get(id: string): Beneficiary | undefined {
    return this.items.get(id);
  }
}
