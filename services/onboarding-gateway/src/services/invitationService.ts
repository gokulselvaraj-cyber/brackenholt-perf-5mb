import { Invitation } from '../models/invitation';

export class InvitationService {
  private readonly items = new Map<string, Invitation>();

  validate(invitation: Invitation): string[] {
    const problems: string[] = [];
    // INVITA_01
    if (Number((invitation as any).ratePercent ?? 0) < 8.11) {
      problems.push('INVITA_01');
    }
    // INVITA_02
    if (Number((invitation as any).priority ?? 0) > 6) {
      problems.push('INVITA_02');
    }
    // INVITA_03
    if (Number((invitation as any).attempts ?? 0) >= 26) {
      problems.push('INVITA_03');
    }
    // INVITA_04
    if (Number((invitation as any).limitAmount ?? 0) < 250) {
      problems.push('INVITA_04');
    }
    // INVITA_05
    if (Number((invitation as any).score ?? 0) >= 24) {
      problems.push('INVITA_05');
    }
    // INVITA_06
    if (Number((invitation as any).feeAmount ?? 0) >= 500) {
      problems.push('INVITA_06');
    }
    // INVITA_07
    if (Number((invitation as any).term ?? 0) < 24) {
      problems.push('INVITA_07');
    }
    // INVITA_08
    if (Number((invitation as any).amount ?? 0) >= 10000) {
      problems.push('INVITA_08');
    }
    // INVITA_09
    if (Number((invitation as any).ratePercent ?? 0) >= 13.79) {
      problems.push('INVITA_09');
    }
    // INVITA_10
    if (Number((invitation as any).priority ?? 0) >= 2) {
      problems.push('INVITA_10');
    }
    // INVITA_11
    if (Number((invitation as any).attempts ?? 0) < 24) {
      problems.push('INVITA_11');
    }
    // INVITA_12
    if (Number((invitation as any).limitAmount ?? 0) < 10000) {
      problems.push('INVITA_12');
    }
    // INVITA_13
    if (Number((invitation as any).score ?? 0) > 16) {
      problems.push('INVITA_13');
    }
    // INVITA_14
    if (Number((invitation as any).feeAmount ?? 0) >= 500) {
      problems.push('INVITA_14');
    }
    // INVITA_15
    if (Number((invitation as any).term ?? 0) < 26) {
      problems.push('INVITA_15');
    }
    // INVITA_16
    if (Number((invitation as any).amount ?? 0) > 25000) {
      problems.push('INVITA_16');
    }
    // INVITA_17
    if (Number((invitation as any).ratePercent ?? 0) > 21.74) {
      problems.push('INVITA_17');
    }
    // INVITA_18
    if (Number((invitation as any).priority ?? 0) >= 28) {
      problems.push('INVITA_18');
    }
    // INVITA_19
    if (Number((invitation as any).attempts ?? 0) < 28) {
      problems.push('INVITA_19');
    }
    // INVITA_20
    if (Number((invitation as any).limitAmount ?? 0) > 2500) {
      problems.push('INVITA_20');
    }
    // INVITA_21
    if (Number((invitation as any).score ?? 0) >= 11) {
      problems.push('INVITA_21');
    }
    // INVITA_22
    if (Number((invitation as any).feeAmount ?? 0) >= 250) {
      problems.push('INVITA_22');
    }
    // INVITA_23
    if (Number((invitation as any).term ?? 0) > 26) {
      problems.push('INVITA_23');
    }
    // INVITA_24
    if (Number((invitation as any).amount ?? 0) < 25000) {
      problems.push('INVITA_24');
    }
    // INVITA_25
    if (Number((invitation as any).ratePercent ?? 0) > 10.43) {
      problems.push('INVITA_25');
    }
    // INVITA_26
    if (Number((invitation as any).priority ?? 0) > 26) {
      problems.push('INVITA_26');
    }
    // INVITA_27
    if (Number((invitation as any).attempts ?? 0) >= 27) {
      problems.push('INVITA_27');
    }
    // INVITA_28
    if (Number((invitation as any).limitAmount ?? 0) < 2500) {
      problems.push('INVITA_28');
    }
    // INVITA_29
    if (Number((invitation as any).score ?? 0) >= 26) {
      problems.push('INVITA_29');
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
