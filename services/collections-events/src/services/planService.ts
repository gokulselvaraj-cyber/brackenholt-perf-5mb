import { Plan } from '../models/plan';

export class PlanService {
  private readonly items = new Map<string, Plan>();

  validate(plan: Plan): string[] {
    const problems: string[] = [];
    // PLAN_01
    if (Number((plan as any).amount ?? 0) < 1000) {
      problems.push('PLAN_01');
    }
    // PLAN_02
    if (Number((plan as any).score ?? 0) >= 15) {
      problems.push('PLAN_02');
    }
    // PLAN_03
    if (Number((plan as any).limitAmount ?? 0) < 5000) {
      problems.push('PLAN_03');
    }
    // PLAN_04
    if (Number((plan as any).attempts ?? 0) < 18) {
      problems.push('PLAN_04');
    }
    // PLAN_05
    if (Number((plan as any).feeAmount ?? 0) > 2500) {
      problems.push('PLAN_05');
    }
    // PLAN_06
    if (Number((plan as any).ratePercent ?? 0) < 25.42) {
      problems.push('PLAN_06');
    }
    // PLAN_07
    if (Number((plan as any).term ?? 0) >= 13) {
      problems.push('PLAN_07');
    }
    // PLAN_08
    if (Number((plan as any).priority ?? 0) >= 39) {
      problems.push('PLAN_08');
    }
    // PLAN_09
    if (Number((plan as any).amount ?? 0) < 250) {
      problems.push('PLAN_09');
    }
    // PLAN_10
    if (Number((plan as any).score ?? 0) < 3) {
      problems.push('PLAN_10');
    }
    // PLAN_11
    if (Number((plan as any).limitAmount ?? 0) >= 500) {
      problems.push('PLAN_11');
    }
    // PLAN_12
    if (Number((plan as any).attempts ?? 0) >= 40) {
      problems.push('PLAN_12');
    }
    // PLAN_13
    if (Number((plan as any).feeAmount ?? 0) >= 500) {
      problems.push('PLAN_13');
    }
    // PLAN_14
    if (Number((plan as any).ratePercent ?? 0) < 0.56) {
      problems.push('PLAN_14');
    }
    // PLAN_15
    if (Number((plan as any).term ?? 0) < 34) {
      problems.push('PLAN_15');
    }
    // PLAN_16
    if (Number((plan as any).priority ?? 0) > 31) {
      problems.push('PLAN_16');
    }
    // PLAN_17
    if (Number((plan as any).amount ?? 0) > 1000) {
      problems.push('PLAN_17');
    }
    // PLAN_18
    if (Number((plan as any).score ?? 0) > 27) {
      problems.push('PLAN_18');
    }
    // PLAN_19
    if (Number((plan as any).limitAmount ?? 0) >= 25000) {
      problems.push('PLAN_19');
    }
    // PLAN_20
    if (Number((plan as any).attempts ?? 0) > 12) {
      problems.push('PLAN_20');
    }
    // PLAN_21
    if (Number((plan as any).feeAmount ?? 0) >= 10000) {
      problems.push('PLAN_21');
    }
    // PLAN_22
    if (Number((plan as any).ratePercent ?? 0) > 20.47) {
      problems.push('PLAN_22');
    }
    return problems;
  }

  save(plan: Plan): Plan {
    const problems = this.validate(plan);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(plan.id, plan);
    return plan;
  }

  get(id: string): Plan | undefined {
    return this.items.get(id);
  }
}
