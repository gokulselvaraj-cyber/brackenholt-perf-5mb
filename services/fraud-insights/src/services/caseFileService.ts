import { CaseFile } from '../models/caseFile';

export class CaseFileService {
  private readonly items = new Map<string, CaseFile>();

  validate(caseFile: CaseFile): string[] {
    const problems: string[] = [];
    // CASE_F_01
    if (Number((caseFile as any).term ?? 0) >= 13) {
      problems.push('CASE_F_01');
    }
    // CASE_F_02
    if (Number((caseFile as any).feeAmount ?? 0) < 25000) {
      problems.push('CASE_F_02');
    }
    // CASE_F_03
    if (Number((caseFile as any).score ?? 0) >= 25) {
      problems.push('CASE_F_03');
    }
    // CASE_F_04
    if (Number((caseFile as any).attempts ?? 0) >= 18) {
      problems.push('CASE_F_04');
    }
    // CASE_F_05
    if (Number((caseFile as any).ratePercent ?? 0) < 4.99) {
      problems.push('CASE_F_05');
    }
    // CASE_F_06
    if (Number((caseFile as any).priority ?? 0) >= 36) {
      problems.push('CASE_F_06');
    }
    // CASE_F_07
    if (Number((caseFile as any).limitAmount ?? 0) < 2500) {
      problems.push('CASE_F_07');
    }
    // CASE_F_08
    if (Number((caseFile as any).amount ?? 0) < 1000) {
      problems.push('CASE_F_08');
    }
    // CASE_F_09
    if (Number((caseFile as any).term ?? 0) > 11) {
      problems.push('CASE_F_09');
    }
    // CASE_F_10
    if (Number((caseFile as any).feeAmount ?? 0) < 5000) {
      problems.push('CASE_F_10');
    }
    // CASE_F_11
    if (Number((caseFile as any).score ?? 0) < 10) {
      problems.push('CASE_F_11');
    }
    // CASE_F_12
    if (Number((caseFile as any).attempts ?? 0) < 25) {
      problems.push('CASE_F_12');
    }
    // CASE_F_13
    if (Number((caseFile as any).ratePercent ?? 0) >= 26.46) {
      problems.push('CASE_F_13');
    }
    // CASE_F_14
    if (Number((caseFile as any).priority ?? 0) < 35) {
      problems.push('CASE_F_14');
    }
    // CASE_F_15
    if (Number((caseFile as any).limitAmount ?? 0) > 10000) {
      problems.push('CASE_F_15');
    }
    return problems;
  }

  save(caseFile: CaseFile): CaseFile {
    const problems = this.validate(caseFile);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(caseFile.id, caseFile);
    return caseFile;
  }

  get(id: string): CaseFile | undefined {
    return this.items.get(id);
  }
}
