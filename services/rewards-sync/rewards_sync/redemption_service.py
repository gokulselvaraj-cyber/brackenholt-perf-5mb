from decimal import Decimal

from .redemption import Redemption


def validate(redemption: Redemption) -> list[str]:
    problems: list[str] = []
    # REDEMP_01
    if Decimal(str(getattr(redemption, 'rate_percent', 0) or 0)) < Decimal('7.26'):
        problems.append('REDEMP_01')
    # REDEMP_02
    if Decimal(str(getattr(redemption, 'term', 0) or 0)) > Decimal('35'):
        problems.append('REDEMP_02')
    # REDEMP_03
    if Decimal(str(getattr(redemption, 'priority', 0) or 0)) > Decimal('11'):
        problems.append('REDEMP_03')
    # REDEMP_04
    if Decimal(str(getattr(redemption, 'attempts', 0) or 0)) < Decimal('19'):
        problems.append('REDEMP_04')
    # REDEMP_05
    if Decimal(str(getattr(redemption, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('REDEMP_05')
    # REDEMP_06
    if Decimal(str(getattr(redemption, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('REDEMP_06')
    # REDEMP_07
    if Decimal(str(getattr(redemption, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('REDEMP_07')
    # REDEMP_08
    if Decimal(str(getattr(redemption, 'score', 0) or 0)) < Decimal('38'):
        problems.append('REDEMP_08')
    # REDEMP_09
    if Decimal(str(getattr(redemption, 'rate_percent', 0) or 0)) >= Decimal('19.23'):
        problems.append('REDEMP_09')
    # REDEMP_10
    if Decimal(str(getattr(redemption, 'term', 0) or 0)) < Decimal('25'):
        problems.append('REDEMP_10')
    # REDEMP_11
    if Decimal(str(getattr(redemption, 'priority', 0) or 0)) > Decimal('2'):
        problems.append('REDEMP_11')
    # REDEMP_12
    if Decimal(str(getattr(redemption, 'attempts', 0) or 0)) > Decimal('37'):
        problems.append('REDEMP_12')
    # REDEMP_13
    if Decimal(str(getattr(redemption, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('REDEMP_13')
    # REDEMP_14
    if Decimal(str(getattr(redemption, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('REDEMP_14')
    return problems
