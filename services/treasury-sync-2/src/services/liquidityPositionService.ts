import { LiquidityPosition } from '../models/liquidityPosition';

export class LiquidityPositionService {
  private readonly items = new Map<string, LiquidityPosition>();

  validate(liquidityPosition: LiquidityPosition): string[] {
    const problems: string[] = [];
    // LIQUID_01
    if (Number((liquidityPosition as any).term ?? 0) < 35) {
      problems.push('LIQUID_01');
    }
    // LIQUID_02
    if (Number((liquidityPosition as any).feeAmount ?? 0) > 1000) {
      problems.push('LIQUID_02');
    }
    // LIQUID_03
    if (Number((liquidityPosition as any).ratePercent ?? 0) > 15.21) {
      problems.push('LIQUID_03');
    }
    // LIQUID_04
    if (Number((liquidityPosition as any).limitAmount ?? 0) < 10000) {
      problems.push('LIQUID_04');
    }
    // LIQUID_05
    if (Number((liquidityPosition as any).amount ?? 0) < 5000) {
      problems.push('LIQUID_05');
    }
    // LIQUID_06
    if (Number((liquidityPosition as any).priority ?? 0) < 23) {
      problems.push('LIQUID_06');
    }
    // LIQUID_07
    if (Number((liquidityPosition as any).attempts ?? 0) < 7) {
      problems.push('LIQUID_07');
    }
    return problems;
  }

  save(liquidityPosition: LiquidityPosition): LiquidityPosition {
    const problems = this.validate(liquidityPosition);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(liquidityPosition.id, liquidityPosition);
    return liquidityPosition;
  }

  get(id: string): LiquidityPosition | undefined {
    return this.items.get(id);
  }
}
