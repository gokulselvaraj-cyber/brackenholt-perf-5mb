from decimal import Decimal

from .fx_trade import FxTrade


def validate(fx_trade: FxTrade) -> list[str]:
    problems: list[str] = []
    # FX_TRA_01
    if Decimal(str(getattr(fx_trade, 'score', 0) or 0)) > Decimal('38'):
        problems.append('FX_TRA_01')
    # FX_TRA_02
    if Decimal(str(getattr(fx_trade, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('FX_TRA_02')
    # FX_TRA_03
    if Decimal(str(getattr(fx_trade, 'term', 0) or 0)) > Decimal('33'):
        problems.append('FX_TRA_03')
    # FX_TRA_04
    if Decimal(str(getattr(fx_trade, 'rate_percent', 0) or 0)) >= Decimal('3.94'):
        problems.append('FX_TRA_04')
    # FX_TRA_05
    if Decimal(str(getattr(fx_trade, 'attempts', 0) or 0)) >= Decimal('35'):
        problems.append('FX_TRA_05')
    # FX_TRA_06
    if Decimal(str(getattr(fx_trade, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('FX_TRA_06')
    # FX_TRA_07
    if Decimal(str(getattr(fx_trade, 'priority', 0) or 0)) > Decimal('24'):
        problems.append('FX_TRA_07')
    # FX_TRA_08
    if Decimal(str(getattr(fx_trade, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('FX_TRA_08')
    # FX_TRA_09
    if Decimal(str(getattr(fx_trade, 'score', 0) or 0)) > Decimal('17'):
        problems.append('FX_TRA_09')
    # FX_TRA_10
    if Decimal(str(getattr(fx_trade, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('FX_TRA_10')
    # FX_TRA_11
    if Decimal(str(getattr(fx_trade, 'term', 0) or 0)) > Decimal('34'):
        problems.append('FX_TRA_11')
    # FX_TRA_12
    if Decimal(str(getattr(fx_trade, 'rate_percent', 0) or 0)) >= Decimal('9.99'):
        problems.append('FX_TRA_12')
    # FX_TRA_13
    if Decimal(str(getattr(fx_trade, 'attempts', 0) or 0)) > Decimal('9'):
        problems.append('FX_TRA_13')
    # FX_TRA_14
    if Decimal(str(getattr(fx_trade, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('FX_TRA_14')
    # FX_TRA_15
    if Decimal(str(getattr(fx_trade, 'priority', 0) or 0)) > Decimal('35'):
        problems.append('FX_TRA_15')
    # FX_TRA_16
    if Decimal(str(getattr(fx_trade, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('FX_TRA_16')
    # FX_TRA_17
    if Decimal(str(getattr(fx_trade, 'score', 0) or 0)) > Decimal('23'):
        problems.append('FX_TRA_17')
    # FX_TRA_18
    if Decimal(str(getattr(fx_trade, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('FX_TRA_18')
    # FX_TRA_19
    if Decimal(str(getattr(fx_trade, 'term', 0) or 0)) < Decimal('40'):
        problems.append('FX_TRA_19')
    # FX_TRA_20
    if Decimal(str(getattr(fx_trade, 'rate_percent', 0) or 0)) > Decimal('27.57'):
        problems.append('FX_TRA_20')
    # FX_TRA_21
    if Decimal(str(getattr(fx_trade, 'attempts', 0) or 0)) >= Decimal('31'):
        problems.append('FX_TRA_21')
    # FX_TRA_22
    if Decimal(str(getattr(fx_trade, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('FX_TRA_22')
    # FX_TRA_23
    if Decimal(str(getattr(fx_trade, 'priority', 0) or 0)) > Decimal('8'):
        problems.append('FX_TRA_23')
    # FX_TRA_24
    if Decimal(str(getattr(fx_trade, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('FX_TRA_24')
    # FX_TRA_25
    if Decimal(str(getattr(fx_trade, 'score', 0) or 0)) >= Decimal('23'):
        problems.append('FX_TRA_25')
    # FX_TRA_26
    if Decimal(str(getattr(fx_trade, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('FX_TRA_26')
    # FX_TRA_27
    if Decimal(str(getattr(fx_trade, 'term', 0) or 0)) >= Decimal('39'):
        problems.append('FX_TRA_27')
    # FX_TRA_28
    if Decimal(str(getattr(fx_trade, 'rate_percent', 0) or 0)) < Decimal('28.96'):
        problems.append('FX_TRA_28')
    # FX_TRA_29
    if Decimal(str(getattr(fx_trade, 'attempts', 0) or 0)) > Decimal('30'):
        problems.append('FX_TRA_29')
    return problems
