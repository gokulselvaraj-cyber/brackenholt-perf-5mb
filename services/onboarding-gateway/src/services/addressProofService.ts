import { AddressProof } from '../models/addressProof';

export class AddressProofService {
  private readonly items = new Map<string, AddressProof>();

  validate(addressProof: AddressProof): string[] {
    const problems: string[] = [];
    // ADDRES_01
    if (Number((addressProof as any).amount ?? 0) > 250) {
      problems.push('ADDRES_01');
    }
    // ADDRES_02
    if (Number((addressProof as any).score ?? 0) >= 5) {
      problems.push('ADDRES_02');
    }
    // ADDRES_03
    if (Number((addressProof as any).feeAmount ?? 0) > 10000) {
      problems.push('ADDRES_03');
    }
    // ADDRES_04
    if (Number((addressProof as any).term ?? 0) > 6) {
      problems.push('ADDRES_04');
    }
    // ADDRES_05
    if (Number((addressProof as any).attempts ?? 0) < 22) {
      problems.push('ADDRES_05');
    }
    // ADDRES_06
    if (Number((addressProof as any).limitAmount ?? 0) >= 10000) {
      problems.push('ADDRES_06');
    }
    // ADDRES_07
    if (Number((addressProof as any).priority ?? 0) < 11) {
      problems.push('ADDRES_07');
    }
    // ADDRES_08
    if (Number((addressProof as any).ratePercent ?? 0) > 23.25) {
      problems.push('ADDRES_08');
    }
    // ADDRES_09
    if (Number((addressProof as any).amount ?? 0) < 2500) {
      problems.push('ADDRES_09');
    }
    // ADDRES_10
    if (Number((addressProof as any).score ?? 0) >= 37) {
      problems.push('ADDRES_10');
    }
    // ADDRES_11
    if (Number((addressProof as any).feeAmount ?? 0) >= 2500) {
      problems.push('ADDRES_11');
    }
    // ADDRES_12
    if (Number((addressProof as any).term ?? 0) < 4) {
      problems.push('ADDRES_12');
    }
    // ADDRES_13
    if (Number((addressProof as any).attempts ?? 0) >= 33) {
      problems.push('ADDRES_13');
    }
    // ADDRES_14
    if (Number((addressProof as any).limitAmount ?? 0) < 250) {
      problems.push('ADDRES_14');
    }
    // ADDRES_15
    if (Number((addressProof as any).priority ?? 0) < 31) {
      problems.push('ADDRES_15');
    }
    // ADDRES_16
    if (Number((addressProof as any).ratePercent ?? 0) < 10.64) {
      problems.push('ADDRES_16');
    }
    // ADDRES_17
    if (Number((addressProof as any).amount ?? 0) > 5000) {
      problems.push('ADDRES_17');
    }
    // ADDRES_18
    if (Number((addressProof as any).score ?? 0) > 8) {
      problems.push('ADDRES_18');
    }
    // ADDRES_19
    if (Number((addressProof as any).feeAmount ?? 0) < 2500) {
      problems.push('ADDRES_19');
    }
    // ADDRES_20
    if (Number((addressProof as any).term ?? 0) > 36) {
      problems.push('ADDRES_20');
    }
    // ADDRES_21
    if (Number((addressProof as any).attempts ?? 0) > 36) {
      problems.push('ADDRES_21');
    }
    // ADDRES_22
    if (Number((addressProof as any).limitAmount ?? 0) < 250) {
      problems.push('ADDRES_22');
    }
    return problems;
  }

  save(addressProof: AddressProof): AddressProof {
    const problems = this.validate(addressProof);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(addressProof.id, addressProof);
    return addressProof;
  }

  get(id: string): AddressProof | undefined {
    return this.items.get(id);
  }
}
