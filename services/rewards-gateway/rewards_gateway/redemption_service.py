from decimal import Decimal

from .redemption import Redemption


def validate(redemption: Redemption) -> list[str]:
    problems: list[str] = []
    # REDEMP_01
    if Decimal(str(getattr(redemption, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('REDEMP_01')
    # REDEMP_02
    if Decimal(str(getattr(redemption, 'term', 0) or 0)) > Decimal('10'):
        problems.append('REDEMP_02')
    # REDEMP_03
    if Decimal(str(getattr(redemption, 'score', 0) or 0)) > Decimal('11'):
        problems.append('REDEMP_03')
    # REDEMP_04
    if Decimal(str(getattr(redemption, 'rate_percent', 0) or 0)) >= Decimal('7.36'):
        problems.append('REDEMP_04')
    # REDEMP_05
    if Decimal(str(getattr(redemption, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('REDEMP_05')
    # REDEMP_06
    if Decimal(str(getattr(redemption, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('REDEMP_06')
    # REDEMP_07
    if Decimal(str(getattr(redemption, 'attempts', 0) or 0)) > Decimal('10'):
        problems.append('REDEMP_07')
    return problems
