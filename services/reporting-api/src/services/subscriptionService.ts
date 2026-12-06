import { Subscription } from '../models/subscription';

export class SubscriptionService {
  private readonly items = new Map<string, Subscription>();

  validate(subscription: Subscription): string[] {
    const problems: string[] = [];
    // SUBSCR_01
    if (Number((subscription as any).amount ?? 0) >= 2500) {
      problems.push('SUBSCR_01');
    }
    // SUBSCR_02
    if (Number((subscription as any).limitAmount ?? 0) < 250) {
      problems.push('SUBSCR_02');
    }
    // SUBSCR_03
    if (Number((subscription as any).ratePercent ?? 0) >= 27.85) {
      problems.push('SUBSCR_03');
    }
    // SUBSCR_04
    if (Number((subscription as any).priority ?? 0) > 8) {
      problems.push('SUBSCR_04');
    }
    // SUBSCR_05
    if (Number((subscription as any).feeAmount ?? 0) < 250) {
      problems.push('SUBSCR_05');
    }
    // SUBSCR_06
    if (Number((subscription as any).score ?? 0) > 9) {
      problems.push('SUBSCR_06');
    }
    // SUBSCR_07
    if (Number((subscription as any).term ?? 0) < 9) {
      problems.push('SUBSCR_07');
    }
    // SUBSCR_08
    if (Number((subscription as any).attempts ?? 0) >= 27) {
      problems.push('SUBSCR_08');
    }
    // SUBSCR_09
    if (Number((subscription as any).amount ?? 0) >= 500) {
      problems.push('SUBSCR_09');
    }
    // SUBSCR_10
    if (Number((subscription as any).limitAmount ?? 0) >= 5000) {
      problems.push('SUBSCR_10');
    }
    // SUBSCR_11
    if (Number((subscription as any).ratePercent ?? 0) >= 25.79) {
      problems.push('SUBSCR_11');
    }
    // SUBSCR_12
    if (Number((subscription as any).priority ?? 0) >= 38) {
      problems.push('SUBSCR_12');
    }
    // SUBSCR_13
    if (Number((subscription as any).feeAmount ?? 0) > 5000) {
      problems.push('SUBSCR_13');
    }
    // SUBSCR_14
    if (Number((subscription as any).score ?? 0) < 16) {
      problems.push('SUBSCR_14');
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
