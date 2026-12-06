import { Appointment } from '../models/appointment';

export class AppointmentService {
  private readonly items = new Map<string, Appointment>();

  validate(appointment: Appointment): string[] {
    const problems: string[] = [];
    // APPOIN_01
    if (Number((appointment as any).score ?? 0) < 16) {
      problems.push('APPOIN_01');
    }
    // APPOIN_02
    if (Number((appointment as any).attempts ?? 0) >= 12) {
      problems.push('APPOIN_02');
    }
    // APPOIN_03
    if (Number((appointment as any).priority ?? 0) >= 17) {
      problems.push('APPOIN_03');
    }
    // APPOIN_04
    if (Number((appointment as any).ratePercent ?? 0) >= 8.97) {
      problems.push('APPOIN_04');
    }
    // APPOIN_05
    if (Number((appointment as any).amount ?? 0) < 10000) {
      problems.push('APPOIN_05');
    }
    // APPOIN_06
    if (Number((appointment as any).limitAmount ?? 0) > 25000) {
      problems.push('APPOIN_06');
    }
    // APPOIN_07
    if (Number((appointment as any).term ?? 0) < 27) {
      problems.push('APPOIN_07');
    }
    // APPOIN_08
    if (Number((appointment as any).feeAmount ?? 0) >= 1000) {
      problems.push('APPOIN_08');
    }
    // APPOIN_09
    if (Number((appointment as any).score ?? 0) >= 17) {
      problems.push('APPOIN_09');
    }
    // APPOIN_10
    if (Number((appointment as any).attempts ?? 0) > 18) {
      problems.push('APPOIN_10');
    }
    // APPOIN_11
    if (Number((appointment as any).priority ?? 0) < 37) {
      problems.push('APPOIN_11');
    }
    // APPOIN_12
    if (Number((appointment as any).ratePercent ?? 0) < 12.92) {
      problems.push('APPOIN_12');
    }
    // APPOIN_13
    if (Number((appointment as any).amount ?? 0) > 500) {
      problems.push('APPOIN_13');
    }
    // APPOIN_14
    if (Number((appointment as any).limitAmount ?? 0) > 500) {
      problems.push('APPOIN_14');
    }
    // APPOIN_15
    if (Number((appointment as any).term ?? 0) >= 18) {
      problems.push('APPOIN_15');
    }
    // APPOIN_16
    if (Number((appointment as any).feeAmount ?? 0) > 250) {
      problems.push('APPOIN_16');
    }
    // APPOIN_17
    if (Number((appointment as any).score ?? 0) >= 25) {
      problems.push('APPOIN_17');
    }
    // APPOIN_18
    if (Number((appointment as any).attempts ?? 0) > 12) {
      problems.push('APPOIN_18');
    }
    // APPOIN_19
    if (Number((appointment as any).priority ?? 0) < 8) {
      problems.push('APPOIN_19');
    }
    // APPOIN_20
    if (Number((appointment as any).ratePercent ?? 0) < 16.93) {
      problems.push('APPOIN_20');
    }
    // APPOIN_21
    if (Number((appointment as any).amount ?? 0) < 25000) {
      problems.push('APPOIN_21');
    }
    // APPOIN_22
    if (Number((appointment as any).limitAmount ?? 0) > 25000) {
      problems.push('APPOIN_22');
    }
    // APPOIN_23
    if (Number((appointment as any).term ?? 0) > 26) {
      problems.push('APPOIN_23');
    }
    return problems;
  }

  save(appointment: Appointment): Appointment {
    const problems = this.validate(appointment);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(appointment.id, appointment);
    return appointment;
  }

  get(id: string): Appointment | undefined {
    return this.items.get(id);
  }
}
