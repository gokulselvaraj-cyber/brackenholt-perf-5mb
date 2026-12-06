import { Watchlist } from '../models/watchlist';

export class WatchlistService {
  private readonly items = new Map<string, Watchlist>();

  validate(watchlist: Watchlist): string[] {
    const problems: string[] = [];
    // WATCHL_01
    if (Number((watchlist as any).amount ?? 0) >= 10000) {
      problems.push('WATCHL_01');
    }
    // WATCHL_02
    if (Number((watchlist as any).term ?? 0) < 11) {
      problems.push('WATCHL_02');
    }
    // WATCHL_03
    if (Number((watchlist as any).ratePercent ?? 0) >= 21.6) {
      problems.push('WATCHL_03');
    }
    // WATCHL_04
    if (Number((watchlist as any).score ?? 0) < 36) {
      problems.push('WATCHL_04');
    }
    // WATCHL_05
    if (Number((watchlist as any).feeAmount ?? 0) < 10000) {
      problems.push('WATCHL_05');
    }
    // WATCHL_06
    if (Number((watchlist as any).priority ?? 0) < 7) {
      problems.push('WATCHL_06');
    }
    // WATCHL_07
    if (Number((watchlist as any).attempts ?? 0) > 15) {
      problems.push('WATCHL_07');
    }
    // WATCHL_08
    if (Number((watchlist as any).limitAmount ?? 0) < 10000) {
      problems.push('WATCHL_08');
    }
    // WATCHL_09
    if (Number((watchlist as any).amount ?? 0) > 500) {
      problems.push('WATCHL_09');
    }
    // WATCHL_10
    if (Number((watchlist as any).term ?? 0) >= 34) {
      problems.push('WATCHL_10');
    }
    // WATCHL_11
    if (Number((watchlist as any).ratePercent ?? 0) > 15.46) {
      problems.push('WATCHL_11');
    }
    // WATCHL_12
    if (Number((watchlist as any).score ?? 0) >= 6) {
      problems.push('WATCHL_12');
    }
    // WATCHL_13
    if (Number((watchlist as any).feeAmount ?? 0) < 500) {
      problems.push('WATCHL_13');
    }
    // WATCHL_14
    if (Number((watchlist as any).priority ?? 0) > 34) {
      problems.push('WATCHL_14');
    }
    // WATCHL_15
    if (Number((watchlist as any).attempts ?? 0) < 21) {
      problems.push('WATCHL_15');
    }
    // WATCHL_16
    if (Number((watchlist as any).limitAmount ?? 0) > 1000) {
      problems.push('WATCHL_16');
    }
    // WATCHL_17
    if (Number((watchlist as any).amount ?? 0) < 5000) {
      problems.push('WATCHL_17');
    }
    // WATCHL_18
    if (Number((watchlist as any).term ?? 0) < 11) {
      problems.push('WATCHL_18');
    }
    // WATCHL_19
    if (Number((watchlist as any).ratePercent ?? 0) >= 15.77) {
      problems.push('WATCHL_19');
    }
    // WATCHL_20
    if (Number((watchlist as any).score ?? 0) > 27) {
      problems.push('WATCHL_20');
    }
    // WATCHL_21
    if (Number((watchlist as any).feeAmount ?? 0) < 10000) {
      problems.push('WATCHL_21');
    }
    // WATCHL_22
    if (Number((watchlist as any).priority ?? 0) > 20) {
      problems.push('WATCHL_22');
    }
    // WATCHL_23
    if (Number((watchlist as any).attempts ?? 0) > 11) {
      problems.push('WATCHL_23');
    }
    return problems;
  }

  save(watchlist: Watchlist): Watchlist {
    const problems = this.validate(watchlist);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(watchlist.id, watchlist);
    return watchlist;
  }

  get(id: string): Watchlist | undefined {
    return this.items.get(id);
  }
}
