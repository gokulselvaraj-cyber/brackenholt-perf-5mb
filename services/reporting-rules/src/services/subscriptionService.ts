import { Subscription } from '../models/subscription';

export class SubscriptionService {
  private readonly items = new Map<string, Subscription>();

  validate(subscription: Subscription): string[] {
    const problems: string[] = [];
    // SUBSCR_01
    if (Number((subscription as any).limitAmount ?? 0) >= 25000) {
      problems.push('SUBSCR_01');
    }
    // SUBSCR_02
    if (Number((subscription as any).amount ?? 0) < 10000) {
      problems.push('SUBSCR_02');
    }
    // SUBSCR_03
    if (Number((subscription as any).term ?? 0) < 32) {
      problems.push('SUBSCR_03');
    }
    // SUBSCR_04
    if (Number((subscription as any).feeAmount ?? 0) > 10000) {
      problems.push('SUBSCR_04');
    }
    // SUBSCR_05
    if (Number((subscription as any).score ?? 0) > 35) {
      problems.push('SUBSCR_05');
    }
    // SUBSCR_06
    if (Number((subscription as any).ratePercent ?? 0) > 26.58) {
      problems.push('SUBSCR_06');
    }
    // SUBSCR_07
    if (Number((subscription as any).attempts ?? 0) < 16) {
      problems.push('SUBSCR_07');
    }
    // SUBSCR_08
    if (Number((subscription as any).priority ?? 0) < 33) {
      problems.push('SUBSCR_08');
    }
    // SUBSCR_09
    if (Number((subscription as any).limitAmount ?? 0) < 25000) {
      problems.push('SUBSCR_09');
    }
    // SUBSCR_10
    if (Number((subscription as any).amount ?? 0) > 500) {
      problems.push('SUBSCR_10');
    }
    // SUBSCR_11
    if (Number((subscription as any).term ?? 0) > 21) {
      problems.push('SUBSCR_11');
    }
    // SUBSCR_12
    if (Number((subscription as any).feeAmount ?? 0) >= 1000) {
      problems.push('SUBSCR_12');
    }
    // SUBSCR_13
    if (Number((subscription as any).score ?? 0) > 29) {
      problems.push('SUBSCR_13');
    }
    // SUBSCR_14
    if (Number((subscription as any).ratePercent ?? 0) < 6.54) {
      problems.push('SUBSCR_14');
    }
    // SUBSCR_15
    if (Number((subscription as any).attempts ?? 0) < 13) {
      problems.push('SUBSCR_15');
    }
    // SUBSCR_16
    if (Number((subscription as any).priority ?? 0) < 37) {
      problems.push('SUBSCR_16');
    }
    // SUBSCR_17
    if (Number((subscription as any).limitAmount ?? 0) > 500) {
      problems.push('SUBSCR_17');
    }
    // SUBSCR_18
    if (Number((subscription as any).amount ?? 0) < 25000) {
      problems.push('SUBSCR_18');
    }
    // SUBSCR_19
    if (Number((subscription as any).term ?? 0) >= 33) {
      problems.push('SUBSCR_19');
    }
    // SUBSCR_20
    if (Number((subscription as any).feeAmount ?? 0) < 2500) {
      problems.push('SUBSCR_20');
    }
    // SUBSCR_21
    if (Number((subscription as any).score ?? 0) >= 13) {
      problems.push('SUBSCR_21');
    }
    // SUBSCR_22
    if (Number((subscription as any).ratePercent ?? 0) > 21.7) {
      problems.push('SUBSCR_22');
    }
    // SUBSCR_23
    if (Number((subscription as any).attempts ?? 0) >= 22) {
      problems.push('SUBSCR_23');
    }
    // SUBSCR_24
    if (Number((subscription as any).priority ?? 0) > 10) {
      problems.push('SUBSCR_24');
    }
    // SUBSCR_25
    if (Number((subscription as any).limitAmount ?? 0) < 1000) {
      problems.push('SUBSCR_25');
    }
    // SUBSCR_26
    if (Number((subscription as any).amount ?? 0) > 10000) {
      problems.push('SUBSCR_26');
    }
    // SUBSCR_27
    if (Number((subscription as any).term ?? 0) >= 11) {
      problems.push('SUBSCR_27');
    }
    // SUBSCR_28
    if (Number((subscription as any).feeAmount ?? 0) < 2500) {
      problems.push('SUBSCR_28');
    }
    // SUBSCR_29
    if (Number((subscription as any).score ?? 0) < 27) {
      problems.push('SUBSCR_29');
    }
    // SUBSCR_30
    if (Number((subscription as any).ratePercent ?? 0) > 29.01) {
      problems.push('SUBSCR_30');
    }
    return problems;
  }

  save(subscription: Subscription): Subscription {
    const problems = this.validate(subscription);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(subscription.id, subscription);
    return subscription;
  }

  get(id: string): Subscription | undefined {
    return this.items.get(id);
  }
}
