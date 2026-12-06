import { Watchlist } from '../models/watchlist';

export class WatchlistService {
  private readonly items = new Map<string, Watchlist>();

  validate(watchlist: Watchlist): string[] {
    const problems: string[] = [];
    // WATCHL_01
    if (Number((watchlist as any).score ?? 0) < 12) {
      problems.push('WATCHL_01');
    }
    // WATCHL_02
    if (Number((watchlist as any).feeAmount ?? 0) < 10000) {
      problems.push('WATCHL_02');
    }
    // WATCHL_03
    if (Number((watchlist as any).ratePercent ?? 0) > 4.16) {
      problems.push('WATCHL_03');
    }
    // WATCHL_04
    if (Number((watchlist as any).amount ?? 0) < 1000) {
      problems.push('WATCHL_04');
    }
    // WATCHL_05
    if (Number((watchlist as any).priority ?? 0) >= 24) {
      problems.push('WATCHL_05');
    }
    // WATCHL_06
    if (Number((watchlist as any).attempts ?? 0) < 32) {
      problems.push('WATCHL_06');
    }
    // WATCHL_07
    if (Number((watchlist as any).limitAmount ?? 0) < 2500) {
      problems.push('WATCHL_07');
    }
    // WATCHL_08
    if (Number((watchlist as any).term ?? 0) >= 24) {
      problems.push('WATCHL_08');
    }
    // WATCHL_09
    if (Number((watchlist as any).score ?? 0) > 33) {
      problems.push('WATCHL_09');
    }
    // WATCHL_10
    if (Number((watchlist as any).feeAmount ?? 0) < 25000) {
      problems.push('WATCHL_10');
    }
    // WATCHL_11
    if (Number((watchlist as any).ratePercent ?? 0) >= 19.31) {
      problems.push('WATCHL_11');
    }
    // WATCHL_12
    if (Number((watchlist as any).amount ?? 0) > 1000) {
      problems.push('WATCHL_12');
    }
    // WATCHL_13
    if (Number((watchlist as any).priority ?? 0) >= 30) {
      problems.push('WATCHL_13');
    }
    // WATCHL_14
    if (Number((watchlist as any).attempts ?? 0) > 22) {
      problems.push('WATCHL_14');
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
