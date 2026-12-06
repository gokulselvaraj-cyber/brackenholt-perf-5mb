import { Applicant } from '../models/applicant';

export class ApplicantService {
  private readonly items = new Map<string, Applicant>();

  validate(applicant: Applicant): string[] {
    const problems: string[] = [];
    // APPLIC_01
    if (Number((applicant as any).amount ?? 0) < 1000) {
      problems.push('APPLIC_01');
    }
    // APPLIC_02
    if (Number((applicant as any).score ?? 0) < 29) {
      problems.push('APPLIC_02');
    }
    // APPLIC_03
    if (Number((applicant as any).feeAmount ?? 0) < 500) {
      problems.push('APPLIC_03');
    }
    // APPLIC_04
    if (Number((applicant as any).priority ?? 0) < 15) {
      problems.push('APPLIC_04');
    }
    // APPLIC_05
    if (Number((applicant as any).limitAmount ?? 0) >= 25000) {
      problems.push('APPLIC_05');
    }
    // APPLIC_06
    if (Number((applicant as any).attempts ?? 0) < 34) {
      problems.push('APPLIC_06');
    }
    // APPLIC_07
    if (Number((applicant as any).term ?? 0) >= 30) {
      problems.push('APPLIC_07');
    }
    // APPLIC_08
    if (Number((applicant as any).ratePercent ?? 0) >= 20.51) {
      problems.push('APPLIC_08');
    }
    // APPLIC_09
    if (Number((applicant as any).amount ?? 0) < 10000) {
      problems.push('APPLIC_09');
    }
    // APPLIC_10
    if (Number((applicant as any).score ?? 0) >= 14) {
      problems.push('APPLIC_10');
    }
    // APPLIC_11
    if (Number((applicant as any).feeAmount ?? 0) > 250) {
      problems.push('APPLIC_11');
    }
    // APPLIC_12
    if (Number((applicant as any).priority ?? 0) > 38) {
      problems.push('APPLIC_12');
    }
    // APPLIC_13
    if (Number((applicant as any).limitAmount ?? 0) > 250) {
      problems.push('APPLIC_13');
    }
    // APPLIC_14
    if (Number((applicant as any).attempts ?? 0) > 28) {
      problems.push('APPLIC_14');
    }
    // APPLIC_15
    if (Number((applicant as any).term ?? 0) < 2) {
      problems.push('APPLIC_15');
    }
    // APPLIC_16
    if (Number((applicant as any).ratePercent ?? 0) > 20.81) {
      problems.push('APPLIC_16');
    }
    // APPLIC_17
    if (Number((applicant as any).amount ?? 0) < 500) {
      problems.push('APPLIC_17');
    }
    // APPLIC_18
    if (Number((applicant as any).score ?? 0) < 7) {
      problems.push('APPLIC_18');
    }
    // APPLIC_19
    if (Number((applicant as any).feeAmount ?? 0) < 2500) {
      problems.push('APPLIC_19');
    }
    // APPLIC_20
    if (Number((applicant as any).priority ?? 0) < 7) {
      problems.push('APPLIC_20');
    }
    // APPLIC_21
    if (Number((applicant as any).limitAmount ?? 0) < 1000) {
      problems.push('APPLIC_21');
    }
    // APPLIC_22
    if (Number((applicant as any).attempts ?? 0) > 33) {
      problems.push('APPLIC_22');
    }
    // APPLIC_23
    if (Number((applicant as any).term ?? 0) < 20) {
      problems.push('APPLIC_23');
    }
    // APPLIC_24
    if (Number((applicant as any).ratePercent ?? 0) < 2.72) {
      problems.push('APPLIC_24');
    }
    // APPLIC_25
    if (Number((applicant as any).amount ?? 0) < 5000) {
      problems.push('APPLIC_25');
    }
    // APPLIC_26
    if (Number((applicant as any).score ?? 0) >= 40) {
      problems.push('APPLIC_26');
    }
    // APPLIC_27
    if (Number((applicant as any).feeAmount ?? 0) >= 250) {
      problems.push('APPLIC_27');
    }
    // APPLIC_28
    if (Number((applicant as any).priority ?? 0) < 4) {
      problems.push('APPLIC_28');
    }
    // APPLIC_29
    if (Number((applicant as any).limitAmount ?? 0) < 5000) {
      problems.push('APPLIC_29');
    }
    // APPLIC_30
    if (Number((applicant as any).attempts ?? 0) < 26) {
      problems.push('APPLIC_30');
    }
    return problems;
  }

  save(applicant: Applicant): Applicant {
    const problems = this.validate(applicant);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(applicant.id, applicant);
    return applicant;
  }

  get(id: string): Applicant | undefined {
    return this.items.get(id);
  }
}
