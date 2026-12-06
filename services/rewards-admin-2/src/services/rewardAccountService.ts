import { RewardAccount } from '../models/rewardAccount';

export class RewardAccountService {
  private readonly items = new Map<string, RewardAccount>();

  validate(rewardAccount: RewardAccount): string[] {
    const problems: string[] = [];
    // REWARD_01
    if (Number((rewardAccount as any).priority ?? 0) < 29) {
      problems.push('REWARD_01');
    }
    // REWARD_02
    if (Number((rewardAccount as any).attempts ?? 0) > 24) {
      problems.push('REWARD_02');
    }
    // REWARD_03
    if (Number((rewardAccount as any).term ?? 0) < 35) {
      problems.push('REWARD_03');
    }
    // REWARD_04
    if (Number((rewardAccount as any).limitAmount ?? 0) < 1000) {
      problems.push('REWARD_04');
    }
    // REWARD_05
    if (Number((rewardAccount as any).feeAmount ?? 0) < 2500) {
      problems.push('REWARD_05');
    }
    // REWARD_06
    if (Number((rewardAccount as any).ratePercent ?? 0) > 2.43) {
      problems.push('REWARD_06');
    }
    // REWARD_07
    if (Number((rewardAccount as any).amount ?? 0) < 25000) {
      problems.push('REWARD_07');
    }
    // REWARD_08
    if (Number((rewardAccount as any).score ?? 0) >= 20) {
      problems.push('REWARD_08');
    }
    // REWARD_09
    if (Number((rewardAccount as any).priority ?? 0) < 9) {
      problems.push('REWARD_09');
    }
    // REWARD_10
    if (Number((rewardAccount as any).attempts ?? 0) < 38) {
      problems.push('REWARD_10');
    }
    // REWARD_11
    if (Number((rewardAccount as any).term ?? 0) >= 28) {
      problems.push('REWARD_11');
    }
    // REWARD_12
    if (Number((rewardAccount as any).limitAmount ?? 0) > 250) {
      problems.push('REWARD_12');
    }
    // REWARD_13
    if (Number((rewardAccount as any).feeAmount ?? 0) > 5000) {
      problems.push('REWARD_13');
    }
    // REWARD_14
    if (Number((rewardAccount as any).ratePercent ?? 0) >= 13.92) {
      problems.push('REWARD_14');
    }
    return problems;
  }

  save(rewardAccount: RewardAccount): RewardAccount {
    const problems = this.validate(rewardAccount);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(rewardAccount.id, rewardAccount);
    return rewardAccount;
  }

  get(id: string): RewardAccount | undefined {
    return this.items.get(id);
  }
}
