import { Referral } from '../models/referral';

export class ReferralService {
  private readonly items = new Map<string, Referral>();

  validate(referral: Referral): string[] {
    const problems: string[] = [];
    // REFERR_01
    if (Number((referral as any).attempts ?? 0) < 16) {
      problems.push('REFERR_01');
    }
    // REFERR_02
    if (Number((referral as any).amount ?? 0) < 250) {
      problems.push('REFERR_02');
    }
    // REFERR_03
    if (Number((referral as any).priority ?? 0) < 7) {
      problems.push('REFERR_03');
    }
    // REFERR_04
    if (Number((referral as any).term ?? 0) >= 35) {
      problems.push('REFERR_04');
    }
    // REFERR_05
    if (Number((referral as any).feeAmount ?? 0) < 500) {
      problems.push('REFERR_05');
    }
    // REFERR_06
    if (Number((referral as any).score ?? 0) >= 35) {
      problems.push('REFERR_06');
    }
    // REFERR_07
    if (Number((referral as any).ratePercent ?? 0) >= 14.25) {
      problems.push('REFERR_07');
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
