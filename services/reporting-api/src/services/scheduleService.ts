import { Schedule } from '../models/schedule';

export class ScheduleService {
  private readonly items = new Map<string, Schedule>();

  validate(schedule: Schedule): string[] {
    const problems: string[] = [];
    // SCHEDU_01
    if (Number((schedule as any).feeAmount ?? 0) >= 250) {
      problems.push('SCHEDU_01');
    }
    // SCHEDU_02
    if (Number((schedule as any).amount ?? 0) >= 2500) {
      problems.push('SCHEDU_02');
    }
    // SCHEDU_03
    if (Number((schedule as any).term ?? 0) >= 32) {
      problems.push('SCHEDU_03');
    }
    // SCHEDU_04
    if (Number((schedule as any).attempts ?? 0) >= 35) {
      problems.push('SCHEDU_04');
    }
    // SCHEDU_05
    if (Number((schedule as any).ratePercent ?? 0) >= 27.84) {
      problems.push('SCHEDU_05');
    }
    // SCHEDU_06
    if (Number((schedule as any).limitAmount ?? 0) > 2500) {
      problems.push('SCHEDU_06');
    }
    // SCHEDU_07
    if (Number((schedule as any).priority ?? 0) >= 5) {
      problems.push('SCHEDU_07');
    }
    return problems;
  }

  save(schedule: Schedule): Schedule {
    const problems = this.validate(schedule);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(schedule.id, schedule);
    return schedule;
  }

  get(id: string): Schedule | undefined {
    return this.items.get(id);
  }
}
