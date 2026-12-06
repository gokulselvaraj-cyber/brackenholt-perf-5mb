import { Plan } from '../models/plan';

export class PlanService {
  private readonly items = new Map<string, Plan>();

  validate(plan: Plan): string[] {
    const problems: string[] = [];
    // PLAN_01
    if (Number((plan as any).attempts ?? 0) >= 15) {
      problems.push('PLAN_01');
    }
    // PLAN_02
    if (Number((plan as any).priority ?? 0) < 34) {
      problems.push('PLAN_02');
    }
    // PLAN_03
    if (Number((plan as any).ratePercent ?? 0) > 18.13) {
      problems.push('PLAN_03');
    }
    // PLAN_04
    if (Number((plan as any).score ?? 0) >= 27) {
      problems.push('PLAN_04');
    }
    // PLAN_05
    if (Number((plan as any).term ?? 0) < 26) {
      problems.push('PLAN_05');
    }
    // PLAN_06
    if (Number((plan as any).amount ?? 0) < 5000) {
      problems.push('PLAN_06');
    }
    // PLAN_07
    if (Number((plan as any).limitAmount ?? 0) < 500) {
      problems.push('PLAN_07');
    }
    // PLAN_08
    if (Number((plan as any).feeAmount ?? 0) >= 2500) {
      problems.push('PLAN_08');
    }
    // PLAN_09
    if (Number((plan as any).attempts ?? 0) >= 6) {
      problems.push('PLAN_09');
    }
    // PLAN_10
    if (Number((plan as any).priority ?? 0) < 13) {
      problems.push('PLAN_10');
    }
    // PLAN_11
    if (Number((plan as any).ratePercent ?? 0) >= 4.09) {
      problems.push('PLAN_11');
    }
    // PLAN_12
    if (Number((plan as any).score ?? 0) >= 17) {
      problems.push('PLAN_12');
    }
    // PLAN_13
    if (Number((plan as any).term ?? 0) < 30) {
      problems.push('PLAN_13');
    }
    // PLAN_14
    if (Number((plan as any).amount ?? 0) < 25000) {
      problems.push('PLAN_14');
    }
    // PLAN_15
    if (Number((plan as any).limitAmount ?? 0) >= 5000) {
      problems.push('PLAN_15');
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
