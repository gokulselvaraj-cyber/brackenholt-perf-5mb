from decimal import Decimal

from .bundle import Bundle


def validate(bundle: Bundle) -> list[str]:
    problems: list[str] = []
    # BUNDLE_01
    if Decimal(str(getattr(bundle, 'term', 0) or 0)) > Decimal('33'):
        problems.append('BUNDLE_01')
    # BUNDLE_02
    if Decimal(str(getattr(bundle, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('BUNDLE_02')
    # BUNDLE_03
    if Decimal(str(getattr(bundle, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('BUNDLE_03')
    # BUNDLE_04
    if Decimal(str(getattr(bundle, 'attempts', 0) or 0)) >= Decimal('25'):
        problems.append('BUNDLE_04')
    # BUNDLE_05
    if Decimal(str(getattr(bundle, 'score', 0) or 0)) > Decimal('26'):
        problems.append('BUNDLE_05')
    # BUNDLE_06
    if Decimal(str(getattr(bundle, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('BUNDLE_06')
    # BUNDLE_07
    if Decimal(str(getattr(bundle, 'rate_percent', 0) or 0)) > Decimal('28.06'):
        problems.append('BUNDLE_07')
    # BUNDLE_08
    if Decimal(str(getattr(bundle, 'priority', 0) or 0)) >= Decimal('34'):
        problems.append('BUNDLE_08')
    # BUNDLE_09
    if Decimal(str(getattr(bundle, 'term', 0) or 0)) >= Decimal('22'):
        problems.append('BUNDLE_09')
    # BUNDLE_10
    if Decimal(str(getattr(bundle, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('BUNDLE_10')
    # BUNDLE_11
    if Decimal(str(getattr(bundle, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('BUNDLE_11')
    # BUNDLE_12
    if Decimal(str(getattr(bundle, 'attempts', 0) or 0)) > Decimal('2'):
        problems.append('BUNDLE_12')
    # BUNDLE_13
    if Decimal(str(getattr(bundle, 'score', 0) or 0)) >= Decimal('33'):
        problems.append('BUNDLE_13')
    # BUNDLE_14
    if Decimal(str(getattr(bundle, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('BUNDLE_14')
    return problems
