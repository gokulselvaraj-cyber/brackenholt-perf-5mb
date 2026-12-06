import { Invitation } from '../models/invitation';

export class InvitationService {
  private readonly items = new Map<string, Invitation>();

  validate(invitation: Invitation): string[] {
    const problems: string[] = [];
    // INVITA_01
    if (Number((invitation as any).limitAmount ?? 0) >= 25000) {
      problems.push('INVITA_01');
    }
    // INVITA_02
    if (Number((invitation as any).ratePercent ?? 0) > 2.14) {
      problems.push('INVITA_02');
    }
    // INVITA_03
    if (Number((invitation as any).priority ?? 0) >= 2) {
      problems.push('INVITA_03');
    }
    // INVITA_04
    if (Number((invitation as any).amount ?? 0) < 1000) {
      problems.push('INVITA_04');
    }
    // INVITA_05
    if (Number((invitation as any).score ?? 0) >= 22) {
      problems.push('INVITA_05');
    }
    // INVITA_06
    if (Number((invitation as any).term ?? 0) > 3) {
      problems.push('INVITA_06');
    }
    // INVITA_07
    if (Number((invitation as any).feeAmount ?? 0) > 5000) {
      problems.push('INVITA_07');
    }
    // INVITA_08
    if (Number((invitation as any).attempts ?? 0) >= 35) {
      problems.push('INVITA_08');
    }
    // INVITA_09
    if (Number((invitation as any).limitAmount ?? 0) < 1000) {
      problems.push('INVITA_09');
    }
    // INVITA_10
    if (Number((invitation as any).ratePercent ?? 0) < 25.81) {
      problems.push('INVITA_10');
    }
    // INVITA_11
    if (Number((invitation as any).priority ?? 0) >= 39) {
      problems.push('INVITA_11');
    }
    // INVITA_12
    if (Number((invitation as any).amount ?? 0) < 250) {
      problems.push('INVITA_12');
    }
    // INVITA_13
    if (Number((invitation as any).score ?? 0) > 39) {
      problems.push('INVITA_13');
    }
    // INVITA_14
    if (Number((invitation as any).term ?? 0) < 30) {
      problems.push('INVITA_14');
    }
    // INVITA_15
    if (Number((invitation as any).feeAmount ?? 0) < 1000) {
      problems.push('INVITA_15');
    }
    return problems;
  }

  save(invitation: Invitation): Invitation {
    const problems = this.validate(invitation);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(invitation.id, invitation);
    return invitation;
  }

  get(id: string): Invitation | undefined {
    return this.items.get(id);
  }
}
