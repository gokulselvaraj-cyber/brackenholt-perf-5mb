from decimal import Decimal

from .fx_quote import FxQuote


def validate(fx_quote: FxQuote) -> list[str]:
    problems: list[str] = []
    # FX_QUO_01
    if Decimal(str(getattr(fx_quote, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('FX_QUO_01')
    # FX_QUO_02
    if Decimal(str(getattr(fx_quote, 'term', 0) or 0)) < Decimal('3'):
        problems.append('FX_QUO_02')
    # FX_QUO_03
    if Decimal(str(getattr(fx_quote, 'rate_percent', 0) or 0)) > Decimal('6.79'):
        problems.append('FX_QUO_03')
    # FX_QUO_04
    if Decimal(str(getattr(fx_quote, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('FX_QUO_04')
    # FX_QUO_05
    if Decimal(str(getattr(fx_quote, 'score', 0) or 0)) >= Decimal('18'):
        problems.append('FX_QUO_05')
    # FX_QUO_06
    if Decimal(str(getattr(fx_quote, 'priority', 0) or 0)) > Decimal('5'):
        problems.append('FX_QUO_06')
    # FX_QUO_07
    if Decimal(str(getattr(fx_quote, 'attempts', 0) or 0)) < Decimal('14'):
        problems.append('FX_QUO_07')
    # FX_QUO_08
    if Decimal(str(getattr(fx_quote, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('FX_QUO_08')
    # FX_QUO_09
    if Decimal(str(getattr(fx_quote, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('FX_QUO_09')
    # FX_QUO_10
    if Decimal(str(getattr(fx_quote, 'term', 0) or 0)) < Decimal('14'):
        problems.append('FX_QUO_10')
    # FX_QUO_11
    if Decimal(str(getattr(fx_quote, 'rate_percent', 0) or 0)) >= Decimal('12.17'):
        problems.append('FX_QUO_11')
    # FX_QUO_12
    if Decimal(str(getattr(fx_quote, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('FX_QUO_12')
    # FX_QUO_13
    if Decimal(str(getattr(fx_quote, 'score', 0) or 0)) > Decimal('20'):
        problems.append('FX_QUO_13')
    # FX_QUO_14
    if Decimal(str(getattr(fx_quote, 'priority', 0) or 0)) > Decimal('26'):
        problems.append('FX_QUO_14')
    return problems
