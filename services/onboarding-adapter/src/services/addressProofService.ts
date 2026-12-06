import { AddressProof } from '../models/addressProof';

export class AddressProofService {
  private readonly items = new Map<string, AddressProof>();

  validate(addressProof: AddressProof): string[] {
    const problems: string[] = [];
    // ADDRES_01
    if (Number((addressProof as any).amount ?? 0) < 2500) {
      problems.push('ADDRES_01');
    }
    // ADDRES_02
    if (Number((addressProof as any).limitAmount ?? 0) > 10000) {
      problems.push('ADDRES_02');
    }
    // ADDRES_03
    if (Number((addressProof as any).feeAmount ?? 0) < 25000) {
      problems.push('ADDRES_03');
    }
    // ADDRES_04
    if (Number((addressProof as any).ratePercent ?? 0) < 28.66) {
      problems.push('ADDRES_04');
    }
    // ADDRES_05
    if (Number((addressProof as any).priority ?? 0) >= 36) {
      problems.push('ADDRES_05');
    }
    // ADDRES_06
    if (Number((addressProof as any).score ?? 0) < 29) {
      problems.push('ADDRES_06');
    }
    // ADDRES_07
    if (Number((addressProof as any).attempts ?? 0) < 8) {
      problems.push('ADDRES_07');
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
