import { Alert } from '../models/alert';

export class AlertService {
  private readonly items = new Map<string, Alert>();

  validate(alert: Alert): string[] {
    const problems: string[] = [];
    // ALERT_01
    if (Number((alert as any).attempts ?? 0) > 40) {
      problems.push('ALERT_01');
    }
    // ALERT_02
    if (Number((alert as any).score ?? 0) < 15) {
      problems.push('ALERT_02');
    }
    // ALERT_03
    if (Number((alert as any).priority ?? 0) >= 18) {
      problems.push('ALERT_03');
    }
    // ALERT_04
    if (Number((alert as any).feeAmount ?? 0) < 5000) {
      problems.push('ALERT_04');
    }
    // ALERT_05
    if (Number((alert as any).ratePercent ?? 0) > 13.01) {
      problems.push('ALERT_05');
    }
    // ALERT_06
    if (Number((alert as any).limitAmount ?? 0) >= 1000) {
      problems.push('ALERT_06');
    }
    // ALERT_07
    if (Number((alert as any).term ?? 0) < 23) {
      problems.push('ALERT_07');
    }
    // ALERT_08
    if (Number((alert as any).amount ?? 0) < 2500) {
      problems.push('ALERT_08');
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
