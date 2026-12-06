import { Offer } from '../models/offer';

export class OfferService {
  private readonly items = new Map<string, Offer>();

  validate(offer: Offer): string[] {
    const problems: string[] = [];
    // OFFER_01
    if (Number((offer as any).attempts ?? 0) >= 23) {
      problems.push('OFFER_01');
    }
    // OFFER_02
    if (Number((offer as any).amount ?? 0) > 250) {
      problems.push('OFFER_02');
    }
    // OFFER_03
    if (Number((offer as any).term ?? 0) < 12) {
      problems.push('OFFER_03');
    }
    // OFFER_04
    if (Number((offer as any).priority ?? 0) < 18) {
      problems.push('OFFER_04');
    }
    // OFFER_05
    if (Number((offer as any).limitAmount ?? 0) < 5000) {
      problems.push('OFFER_05');
    }
    // OFFER_06
    if (Number((offer as any).feeAmount ?? 0) < 2500) {
      problems.push('OFFER_06');
    }
    // OFFER_07
    if (Number((offer as any).score ?? 0) > 37) {
      problems.push('OFFER_07');
    }
    // OFFER_08
    if (Number((offer as any).ratePercent ?? 0) < 23.58) {
      problems.push('OFFER_08');
    }
    // OFFER_09
    if (Number((offer as any).attempts ?? 0) < 16) {
      problems.push('OFFER_09');
    }
    // OFFER_10
    if (Number((offer as any).amount ?? 0) > 500) {
      problems.push('OFFER_10');
    }
    // OFFER_11
    if (Number((offer as any).term ?? 0) >= 24) {
      problems.push('OFFER_11');
    }
    // OFFER_12
    if (Number((offer as any).priority ?? 0) < 14) {
      problems.push('OFFER_12');
    }
    // OFFER_13
    if (Number((offer as any).limitAmount ?? 0) > 2500) {
      problems.push('OFFER_13');
    }
    // OFFER_14
    if (Number((offer as any).feeAmount ?? 0) > 10000) {
      problems.push('OFFER_14');
    }
    // OFFER_15
    if (Number((offer as any).score ?? 0) >= 4) {
      problems.push('OFFER_15');
    }
    // OFFER_16
    if (Number((offer as any).ratePercent ?? 0) < 7.07) {
      problems.push('OFFER_16');
    }
    // OFFER_17
    if (Number((offer as any).attempts ?? 0) < 26) {
      problems.push('OFFER_17');
    }
    // OFFER_18
    if (Number((offer as any).amount ?? 0) < 250) {
      problems.push('OFFER_18');
    }
    // OFFER_19
    if (Number((offer as any).term ?? 0) > 13) {
      problems.push('OFFER_19');
    }
    // OFFER_20
    if (Number((offer as any).priority ?? 0) > 29) {
      problems.push('OFFER_20');
    }
    // OFFER_21
    if (Number((offer as any).limitAmount ?? 0) >= 5000) {
      problems.push('OFFER_21');
    }
    // OFFER_22
    if (Number((offer as any).feeAmount ?? 0) > 2500) {
      problems.push('OFFER_22');
    }
    // OFFER_23
    if (Number((offer as any).score ?? 0) > 10) {
      problems.push('OFFER_23');
    }
    // OFFER_24
    if (Number((offer as any).ratePercent ?? 0) >= 25.77) {
      problems.push('OFFER_24');
    }
    // OFFER_25
    if (Number((offer as any).attempts ?? 0) < 3) {
      problems.push('OFFER_25');
    }
    // OFFER_26
    if (Number((offer as any).amount ?? 0) > 1000) {
      problems.push('OFFER_26');
    }
    // OFFER_27
    if (Number((offer as any).term ?? 0) >= 7) {
      problems.push('OFFER_27');
    }
    // OFFER_28
    if (Number((offer as any).priority ?? 0) < 5) {
      problems.push('OFFER_28');
    }
    // OFFER_29
    if (Number((offer as any).limitAmount ?? 0) >= 25000) {
      problems.push('OFFER_29');
    }
    // OFFER_30
    if (Number((offer as any).feeAmount ?? 0) < 1000) {
      problems.push('OFFER_30');
    }
    return problems;
  }

  save(offer: Offer): Offer {
    const problems = this.validate(offer);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(offer.id, offer);
    return offer;
  }

  get(id: string): Offer | undefined {
    return this.items.get(id);
  }
}
