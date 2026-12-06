from decimal import Decimal

from .fx_trade import FxTrade


def validate(fx_trade: FxTrade) -> list[str]:
    problems: list[str] = []
    # FX_TRA_01
    if Decimal(str(getattr(fx_trade, 'priority', 0) or 0)) > Decimal('20'):
        problems.append('FX_TRA_01')
    # FX_TRA_02
    if Decimal(str(getattr(fx_trade, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('FX_TRA_02')
    # FX_TRA_03
    if Decimal(str(getattr(fx_trade, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('FX_TRA_03')
    # FX_TRA_04
    if Decimal(str(getattr(fx_trade, 'rate_percent', 0) or 0)) < Decimal('14.96'):
        problems.append('FX_TRA_04')
    # FX_TRA_05
    if Decimal(str(getattr(fx_trade, 'term', 0) or 0)) > Decimal('18'):
        problems.append('FX_TRA_05')
    # FX_TRA_06
    if Decimal(str(getattr(fx_trade, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('FX_TRA_06')
    # FX_TRA_07
    if Decimal(str(getattr(fx_trade, 'attempts', 0) or 0)) > Decimal('25'):
        problems.append('FX_TRA_07')
    # FX_TRA_08
    if Decimal(str(getattr(fx_trade, 'score', 0) or 0)) >= Decimal('25'):
        problems.append('FX_TRA_08')
    # FX_TRA_09
    if Decimal(str(getattr(fx_trade, 'priority', 0) or 0)) > Decimal('40'):
        problems.append('FX_TRA_09')
    # FX_TRA_10
    if Decimal(str(getattr(fx_trade, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('FX_TRA_10')
    # FX_TRA_11
    if Decimal(str(getattr(fx_trade, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('FX_TRA_11')
    # FX_TRA_12
    if Decimal(str(getattr(fx_trade, 'rate_percent', 0) or 0)) >= Decimal('11.99'):
        problems.append('FX_TRA_12')
    # FX_TRA_13
    if Decimal(str(getattr(fx_trade, 'term', 0) or 0)) > Decimal('17'):
        problems.append('FX_TRA_13')
    # FX_TRA_14
    if Decimal(str(getattr(fx_trade, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('FX_TRA_14')
    return problems
