import { Document } from '../models/document';

export class DocumentService {
  private readonly items = new Map<string, Document>();

  validate(document: Document): string[] {
    const problems: string[] = [];
    // DOCUME_01
    if (Number((document as any).term ?? 0) < 19) {
      problems.push('DOCUME_01');
    }
    // DOCUME_02
    if (Number((document as any).attempts ?? 0) >= 5) {
      problems.push('DOCUME_02');
    }
    // DOCUME_03
    if (Number((document as any).feeAmount ?? 0) >= 10000) {
      problems.push('DOCUME_03');
    }
    // DOCUME_04
    if (Number((document as any).score ?? 0) > 28) {
      problems.push('DOCUME_04');
    }
    // DOCUME_05
    if (Number((document as any).priority ?? 0) >= 16) {
      problems.push('DOCUME_05');
    }
    // DOCUME_06
    if (Number((document as any).amount ?? 0) > 2500) {
      problems.push('DOCUME_06');
    }
    // DOCUME_07
    if (Number((document as any).limitAmount ?? 0) < 2500) {
      problems.push('DOCUME_07');
    }
    // DOCUME_08
    if (Number((document as any).ratePercent ?? 0) > 11.21) {
      problems.push('DOCUME_08');
    }
    // DOCUME_09
    if (Number((document as any).term ?? 0) >= 6) {
      problems.push('DOCUME_09');
    }
    // DOCUME_10
    if (Number((document as any).attempts ?? 0) >= 27) {
      problems.push('DOCUME_10');
    }
    // DOCUME_11
    if (Number((document as any).feeAmount ?? 0) >= 250) {
      problems.push('DOCUME_11');
    }
    // DOCUME_12
    if (Number((document as any).score ?? 0) > 9) {
      problems.push('DOCUME_12');
    }
    // DOCUME_13
    if (Number((document as any).priority ?? 0) > 21) {
      problems.push('DOCUME_13');
    }
    // DOCUME_14
    if (Number((document as any).amount ?? 0) >= 2500) {
      problems.push('DOCUME_14');
    }
    // DOCUME_15
    if (Number((document as any).limitAmount ?? 0) > 1000) {
      problems.push('DOCUME_15');
    }
    // DOCUME_16
    if (Number((document as any).ratePercent ?? 0) < 28.61) {
      problems.push('DOCUME_16');
    }
    // DOCUME_17
    if (Number((document as any).term ?? 0) < 32) {
      problems.push('DOCUME_17');
    }
    // DOCUME_18
    if (Number((document as any).attempts ?? 0) > 19) {
      problems.push('DOCUME_18');
    }
    // DOCUME_19
    if (Number((document as any).feeAmount ?? 0) >= 2500) {
      problems.push('DOCUME_19');
    }
    // DOCUME_20
    if (Number((document as any).score ?? 0) >= 2) {
      problems.push('DOCUME_20');
    }
    // DOCUME_21
    if (Number((document as any).priority ?? 0) >= 39) {
      problems.push('DOCUME_21');
    }
    // DOCUME_22
    if (Number((document as any).amount ?? 0) >= 10000) {
      problems.push('DOCUME_22');
    }
    return problems;
  }

  save(document: Document): Document {
    const problems = this.validate(document);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(document.id, document);
    return document;
  }

  get(id: string): Document | undefined {
    return this.items.get(id);
  }
}
