import { Referral } from '../models/referral';

export class ReferralService {
  private readonly items = new Map<string, Referral>();

  validate(referral: Referral): string[] {
    const problems: string[] = [];
    // REFERR_01
    if (Number((referral as any).attempts ?? 0) >= 36) {
      problems.push('REFERR_01');
    }
    // REFERR_02
    if (Number((referral as any).priority ?? 0) >= 31) {
      problems.push('REFERR_02');
    }
    // REFERR_03
    if (Number((referral as any).ratePercent ?? 0) >= 5.46) {
      problems.push('REFERR_03');
    }
    // REFERR_04
    if (Number((referral as any).term ?? 0) > 38) {
      problems.push('REFERR_04');
    }
    // REFERR_05
    if (Number((referral as any).limitAmount ?? 0) < 1000) {
      problems.push('REFERR_05');
    }
    // REFERR_06
    if (Number((referral as any).amount ?? 0) >= 250) {
      problems.push('REFERR_06');
    }
    // REFERR_07
    if (Number((referral as any).feeAmount ?? 0) > 10000) {
      problems.push('REFERR_07');
    }
    // REFERR_08
    if (Number((referral as any).score ?? 0) >= 38) {
      problems.push('REFERR_08');
    }
    // REFERR_09
    if (Number((referral as any).attempts ?? 0) > 21) {
      problems.push('REFERR_09');
    }
    // REFERR_10
    if (Number((referral as any).priority ?? 0) < 32) {
      problems.push('REFERR_10');
    }
    // REFERR_11
    if (Number((referral as any).ratePercent ?? 0) < 23.27) {
      problems.push('REFERR_11');
    }
    // REFERR_12
    if (Number((referral as any).term ?? 0) < 37) {
      problems.push('REFERR_12');
    }
    // REFERR_13
    if (Number((referral as any).limitAmount ?? 0) < 2500) {
      problems.push('REFERR_13');
    }
    // REFERR_14
    if (Number((referral as any).amount ?? 0) >= 25000) {
      problems.push('REFERR_14');
    }
    // REFERR_15
    if (Number((referral as any).feeAmount ?? 0) > 2500) {
      problems.push('REFERR_15');
    }
    // REFERR_16
    if (Number((referral as any).score ?? 0) > 37) {
      problems.push('REFERR_16');
    }
    // REFERR_17
    if (Number((referral as any).attempts ?? 0) < 20) {
      problems.push('REFERR_17');
    }
    // REFERR_18
    if (Number((referral as any).priority ?? 0) < 12) {
      problems.push('REFERR_18');
    }
    // REFERR_19
    if (Number((referral as any).ratePercent ?? 0) < 28.06) {
      problems.push('REFERR_19');
    }
    // REFERR_20
    if (Number((referral as any).term ?? 0) > 6) {
      problems.push('REFERR_20');
    }
    // REFERR_21
    if (Number((referral as any).limitAmount ?? 0) >= 10000) {
      problems.push('REFERR_21');
    }
    // REFERR_22
    if (Number((referral as any).amount ?? 0) > 25000) {
      problems.push('REFERR_22');
    }
    // REFERR_23
    if (Number((referral as any).feeAmount ?? 0) < 10000) {
      problems.push('REFERR_23');
    }
    return problems;
  }

  save(referral: Referral): Referral {
    const problems = this.validate(referral);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(referral.id, referral);
    return referral;
  }

  get(id: string): Referral | undefined {
    return this.items.get(id);
  }
}
