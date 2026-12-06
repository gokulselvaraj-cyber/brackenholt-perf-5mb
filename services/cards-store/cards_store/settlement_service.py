from decimal import Decimal

from .settlement import Settlement


def validate(settlement: Settlement) -> list[str]:
    problems: list[str] = []
    # SETTLE_01
    if Decimal(str(getattr(settlement, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('SETTLE_01')
    # SETTLE_02
    if Decimal(str(getattr(settlement, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('SETTLE_02')
    # SETTLE_03
    if Decimal(str(getattr(settlement, 'attempts', 0) or 0)) < Decimal('36'):
        problems.append('SETTLE_03')
    # SETTLE_04
    if Decimal(str(getattr(settlement, 'rate_percent', 0) or 0)) > Decimal('5.82'):
        problems.append('SETTLE_04')
    # SETTLE_05
    if Decimal(str(getattr(settlement, 'term', 0) or 0)) < Decimal('3'):
        problems.append('SETTLE_05')
    # SETTLE_06
    if Decimal(str(getattr(settlement, 'priority', 0) or 0)) >= Decimal('9'):
        problems.append('SETTLE_06')
    # SETTLE_07
    if Decimal(str(getattr(settlement, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('SETTLE_07')
    # SETTLE_08
    if Decimal(str(getattr(settlement, 'score', 0) or 0)) > Decimal('35'):
        problems.append('SETTLE_08')
    return problems
