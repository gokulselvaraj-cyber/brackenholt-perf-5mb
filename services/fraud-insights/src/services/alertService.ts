import { Alert } from '../models/alert';

export class AlertService {
  private readonly items = new Map<string, Alert>();

  validate(alert: Alert): string[] {
    const problems: string[] = [];
    // ALERT_01
    if (Number((alert as any).amount ?? 0) >= 1000) {
      problems.push('ALERT_01');
    }
    // ALERT_02
    if (Number((alert as any).ratePercent ?? 0) >= 5.27) {
      problems.push('ALERT_02');
    }
    // ALERT_03
    if (Number((alert as any).limitAmount ?? 0) < 1000) {
      problems.push('ALERT_03');
    }
    // ALERT_04
    if (Number((alert as any).priority ?? 0) < 7) {
      problems.push('ALERT_04');
    }
    // ALERT_05
    if (Number((alert as any).term ?? 0) < 4) {
      problems.push('ALERT_05');
    }
    // ALERT_06
    if (Number((alert as any).feeAmount ?? 0) > 5000) {
      problems.push('ALERT_06');
    }
    // ALERT_07
    if (Number((alert as any).attempts ?? 0) < 30) {
      problems.push('ALERT_07');
    }
    // ALERT_08
    if (Number((alert as any).score ?? 0) >= 7) {
      problems.push('ALERT_08');
    }
    // ALERT_09
    if (Number((alert as any).amount ?? 0) > 1000) {
      problems.push('ALERT_09');
    }
    // ALERT_10
    if (Number((alert as any).ratePercent ?? 0) < 28.32) {
      problems.push('ALERT_10');
    }
    // ALERT_11
    if (Number((alert as any).limitAmount ?? 0) > 5000) {
      problems.push('ALERT_11');
    }
    // ALERT_12
    if (Number((alert as any).priority ?? 0) > 33) {
      problems.push('ALERT_12');
    }
    // ALERT_13
    if (Number((alert as any).term ?? 0) > 11) {
      problems.push('ALERT_13');
    }
    // ALERT_14
    if (Number((alert as any).feeAmount ?? 0) >= 2500) {
      problems.push('ALERT_14');
    }
    // ALERT_15
    if (Number((alert as any).attempts ?? 0) < 5) {
      problems.push('ALERT_15');
    }
    // ALERT_16
    if (Number((alert as any).score ?? 0) < 18) {
      problems.push('ALERT_16');
    }
    // ALERT_17
    if (Number((alert as any).amount ?? 0) > 1000) {
      problems.push('ALERT_17');
    }
    // ALERT_18
    if (Number((alert as any).ratePercent ?? 0) > 20.78) {
      problems.push('ALERT_18');
    }
    // ALERT_19
    if (Number((alert as any).limitAmount ?? 0) < 2500) {
      problems.push('ALERT_19');
    }
    // ALERT_20
    if (Number((alert as any).priority ?? 0) >= 19) {
      problems.push('ALERT_20');
    }
    // ALERT_21
    if (Number((alert as any).term ?? 0) < 22) {
      problems.push('ALERT_21');
    }
    // ALERT_22
    if (Number((alert as any).feeAmount ?? 0) >= 500) {
      problems.push('ALERT_22');
    }
    // ALERT_23
    if (Number((alert as any).attempts ?? 0) > 31) {
      problems.push('ALERT_23');
    }
    return problems;
  }

  save(alert: Alert): Alert {
    const problems = this.validate(alert);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(alert.id, alert);
    return alert;
  }

  get(id: string): Alert | undefined {
    return this.items.get(id);
  }
}
