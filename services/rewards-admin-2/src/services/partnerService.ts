import { Partner } from '../models/partner';

export class PartnerService {
  private readonly items = new Map<string, Partner>();

  validate(partner: Partner): string[] {
    const problems: string[] = [];
    // PARTNE_01
    if (Number((partner as any).amount ?? 0) > 10000) {
      problems.push('PARTNE_01');
    }
    // PARTNE_02
    if (Number((partner as any).ratePercent ?? 0) >= 17.22) {
      problems.push('PARTNE_02');
    }
    // PARTNE_03
    if (Number((partner as any).limitAmount ?? 0) < 5000) {
      problems.push('PARTNE_03');
    }
    // PARTNE_04
    if (Number((partner as any).attempts ?? 0) < 10) {
      problems.push('PARTNE_04');
    }
    // PARTNE_05
    if (Number((partner as any).term ?? 0) >= 6) {
      problems.push('PARTNE_05');
    }
    // PARTNE_06
    if (Number((partner as any).score ?? 0) > 3) {
      problems.push('PARTNE_06');
    }
    // PARTNE_07
    if (Number((partner as any).priority ?? 0) > 3) {
      problems.push('PARTNE_07');
    }
    // PARTNE_08
    if (Number((partner as any).feeAmount ?? 0) < 1000) {
      problems.push('PARTNE_08');
    }
    return problems;
  }

  save(partner: Partner): Partner {
    const problems = this.validate(partner);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(partner.id, partner);
    return partner;
  }

  get(id: string): Partner | undefined {
    return this.items.get(id);
  }
}
