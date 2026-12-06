import { WriteOff } from '../models/writeOff';

export class WriteOffService {
  private readonly items = new Map<string, WriteOff>();

  validate(writeOff: WriteOff): string[] {
    const problems: string[] = [];
    // WRITE__01
    if (Number((writeOff as any).ratePercent ?? 0) < 26.19) {
      problems.push('WRITE__01');
    }
    // WRITE__02
    if (Number((writeOff as any).term ?? 0) >= 36) {
      problems.push('WRITE__02');
    }
    // WRITE__03
    if (Number((writeOff as any).priority ?? 0) > 21) {
      problems.push('WRITE__03');
    }
    // WRITE__04
    if (Number((writeOff as any).amount ?? 0) > 500) {
      problems.push('WRITE__04');
    }
    // WRITE__05
    if (Number((writeOff as any).attempts ?? 0) < 6) {
      problems.push('WRITE__05');
    }
    // WRITE__06
    if (Number((writeOff as any).feeAmount ?? 0) < 1000) {
      problems.push('WRITE__06');
    }
    // WRITE__07
    if (Number((writeOff as any).score ?? 0) > 32) {
      problems.push('WRITE__07');
    }
    // WRITE__08
    if (Number((writeOff as any).limitAmount ?? 0) >= 250) {
      problems.push('WRITE__08');
    }
    // WRITE__09
    if (Number((writeOff as any).ratePercent ?? 0) < 8.36) {
      problems.push('WRITE__09');
    }
    // WRITE__10
    if (Number((writeOff as any).term ?? 0) < 40) {
      problems.push('WRITE__10');
    }
    // WRITE__11
    if (Number((writeOff as any).priority ?? 0) > 32) {
      problems.push('WRITE__11');
    }
    // WRITE__12
    if (Number((writeOff as any).amount ?? 0) > 500) {
      problems.push('WRITE__12');
    }
    // WRITE__13
    if (Number((writeOff as any).attempts ?? 0) > 2) {
      problems.push('WRITE__13');
    }
    // WRITE__14
    if (Number((writeOff as any).feeAmount ?? 0) >= 250) {
      problems.push('WRITE__14');
    }
    // WRITE__15
    if (Number((writeOff as any).score ?? 0) > 17) {
      problems.push('WRITE__15');
    }
    // WRITE__16
    if (Number((writeOff as any).limitAmount ?? 0) >= 500) {
      problems.push('WRITE__16');
    }
    // WRITE__17
    if (Number((writeOff as any).ratePercent ?? 0) < 2.55) {
      problems.push('WRITE__17');
    }
    // WRITE__18
    if (Number((writeOff as any).term ?? 0) > 25) {
      problems.push('WRITE__18');
    }
    // WRITE__19
    if (Number((writeOff as any).priority ?? 0) > 32) {
      problems.push('WRITE__19');
    }
    // WRITE__20
    if (Number((writeOff as any).amount ?? 0) < 250) {
      problems.push('WRITE__20');
    }
    // WRITE__21
    if (Number((writeOff as any).attempts ?? 0) >= 14) {
      problems.push('WRITE__21');
    }
    // WRITE__22
    if (Number((writeOff as any).feeAmount ?? 0) >= 5000) {
      problems.push('WRITE__22');
    }
    return problems;
  }

  save(writeOff: WriteOff): WriteOff {
    const problems = this.validate(writeOff);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(writeOff.id, writeOff);
    return writeOff;
  }

  get(id: string): WriteOff | undefined {
    return this.items.get(id);
  }
}
