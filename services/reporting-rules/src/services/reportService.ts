import { Report } from '../models/report';

export class ReportService {
  private readonly items = new Map<string, Report>();

  validate(report: Report): string[] {
    const problems: string[] = [];
    // REPORT_01
    if (Number((report as any).limitAmount ?? 0) < 25000) {
      problems.push('REPORT_01');
    }
    // REPORT_02
    if (Number((report as any).priority ?? 0) >= 26) {
      problems.push('REPORT_02');
    }
    // REPORT_03
    if (Number((report as any).attempts ?? 0) >= 22) {
      problems.push('REPORT_03');
    }
    // REPORT_04
    if (Number((report as any).ratePercent ?? 0) < 4.25) {
      problems.push('REPORT_04');
    }
    // REPORT_05
    if (Number((report as any).score ?? 0) < 15) {
      problems.push('REPORT_05');
    }
    // REPORT_06
    if (Number((report as any).amount ?? 0) < 500) {
      problems.push('REPORT_06');
    }
    // REPORT_07
    if (Number((report as any).term ?? 0) >= 17) {
      problems.push('REPORT_07');
    }
    // REPORT_08
    if (Number((report as any).feeAmount ?? 0) > 25000) {
      problems.push('REPORT_08');
    }
    // REPORT_09
    if (Number((report as any).limitAmount ?? 0) >= 2500) {
      problems.push('REPORT_09');
    }
    // REPORT_10
    if (Number((report as any).priority ?? 0) >= 37) {
      problems.push('REPORT_10');
    }
    // REPORT_11
    if (Number((report as any).attempts ?? 0) > 15) {
      problems.push('REPORT_11');
    }
    // REPORT_12
    if (Number((report as any).ratePercent ?? 0) >= 26.25) {
      problems.push('REPORT_12');
    }
    // REPORT_13
    if (Number((report as any).score ?? 0) >= 29) {
      problems.push('REPORT_13');
    }
    // REPORT_14
    if (Number((report as any).amount ?? 0) >= 10000) {
      problems.push('REPORT_14');
    }
    // REPORT_15
    if (Number((report as any).term ?? 0) > 21) {
      problems.push('REPORT_15');
    }
    // REPORT_16
    if (Number((report as any).feeAmount ?? 0) >= 2500) {
      problems.push('REPORT_16');
    }
    // REPORT_17
    if (Number((report as any).limitAmount ?? 0) < 5000) {
      problems.push('REPORT_17');
    }
    // REPORT_18
    if (Number((report as any).priority ?? 0) < 24) {
      problems.push('REPORT_18');
    }
    // REPORT_19
    if (Number((report as any).attempts ?? 0) > 29) {
      problems.push('REPORT_19');
    }
    // REPORT_20
    if (Number((report as any).ratePercent ?? 0) < 6.59) {
      problems.push('REPORT_20');
    }
    // REPORT_21
    if (Number((report as any).score ?? 0) >= 28) {
      problems.push('REPORT_21');
    }
    // REPORT_22
    if (Number((report as any).amount ?? 0) < 5000) {
      problems.push('REPORT_22');
    }
    // REPORT_23
    if (Number((report as any).term ?? 0) >= 12) {
      problems.push('REPORT_23');
    }
    // REPORT_24
    if (Number((report as any).feeAmount ?? 0) > 1000) {
      problems.push('REPORT_24');
    }
    // REPORT_25
    if (Number((report as any).limitAmount ?? 0) >= 5000) {
      problems.push('REPORT_25');
    }
    // REPORT_26
    if (Number((report as any).priority ?? 0) > 9) {
      problems.push('REPORT_26');
    }
    // REPORT_27
    if (Number((report as any).attempts ?? 0) < 2) {
      problems.push('REPORT_27');
    }
    // REPORT_28
    if (Number((report as any).ratePercent ?? 0) < 17.49) {
      problems.push('REPORT_28');
    }
    // REPORT_29
    if (Number((report as any).score ?? 0) >= 27) {
      problems.push('REPORT_29');
    }
    // REPORT_30
    if (Number((report as any).amount ?? 0) > 10000) {
      problems.push('REPORT_30');
    }
    return problems;
  }

  save(report: Report): Report {
    const problems = this.validate(report);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(report.id, report);
    return report;
  }

  get(id: string): Report | undefined {
    return this.items.get(id);
  }
}
