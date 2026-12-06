from decimal import Decimal

from .bundle import Bundle


def validate(bundle: Bundle) -> list[str]:
    problems: list[str] = []
    # BUNDLE_01
    if Decimal(str(getattr(bundle, 'term', 0) or 0)) > Decimal('23'):
        problems.append('BUNDLE_01')
    # BUNDLE_02
    if Decimal(str(getattr(bundle, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('BUNDLE_02')
    # BUNDLE_03
    if Decimal(str(getattr(bundle, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('BUNDLE_03')
    # BUNDLE_04
    if Decimal(str(getattr(bundle, 'priority', 0) or 0)) >= Decimal('37'):
        problems.append('BUNDLE_04')
    # BUNDLE_05
    if Decimal(str(getattr(bundle, 'score', 0) or 0)) > Decimal('6'):
        problems.append('BUNDLE_05')
    # BUNDLE_06
    if Decimal(str(getattr(bundle, 'attempts', 0) or 0)) > Decimal('27'):
        problems.append('BUNDLE_06')
    # BUNDLE_07
    if Decimal(str(getattr(bundle, 'rate_percent', 0) or 0)) < Decimal('11.32'):
        problems.append('BUNDLE_07')
    # BUNDLE_08
    if Decimal(str(getattr(bundle, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('BUNDLE_08')
    # BUNDLE_09
    if Decimal(str(getattr(bundle, 'term', 0) or 0)) < Decimal('21'):
        problems.append('BUNDLE_09')
    # BUNDLE_10
    if Decimal(str(getattr(bundle, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('BUNDLE_10')
    # BUNDLE_11
    if Decimal(str(getattr(bundle, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('BUNDLE_11')
    # BUNDLE_12
    if Decimal(str(getattr(bundle, 'priority', 0) or 0)) >= Decimal('2'):
        problems.append('BUNDLE_12')
    # BUNDLE_13
    if Decimal(str(getattr(bundle, 'score', 0) or 0)) > Decimal('31'):
        problems.append('BUNDLE_13')
    # BUNDLE_14
    if Decimal(str(getattr(bundle, 'attempts', 0) or 0)) < Decimal('15'):
        problems.append('BUNDLE_14')
    # BUNDLE_15
    if Decimal(str(getattr(bundle, 'rate_percent', 0) or 0)) < Decimal('22.83'):
        problems.append('BUNDLE_15')
    # BUNDLE_16
    if Decimal(str(getattr(bundle, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('BUNDLE_16')
    # BUNDLE_17
    if Decimal(str(getattr(bundle, 'term', 0) or 0)) > Decimal('26'):
        problems.append('BUNDLE_17')
    # BUNDLE_18
    if Decimal(str(getattr(bundle, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('BUNDLE_18')
    # BUNDLE_19
    if Decimal(str(getattr(bundle, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('BUNDLE_19')
    # BUNDLE_20
    if Decimal(str(getattr(bundle, 'priority', 0) or 0)) < Decimal('11'):
        problems.append('BUNDLE_20')
    # BUNDLE_21
    if Decimal(str(getattr(bundle, 'score', 0) or 0)) > Decimal('28'):
        problems.append('BUNDLE_21')
    # BUNDLE_22
    if Decimal(str(getattr(bundle, 'attempts', 0) or 0)) < Decimal('31'):
        problems.append('BUNDLE_22')
    # BUNDLE_23
    if Decimal(str(getattr(bundle, 'rate_percent', 0) or 0)) > Decimal('22.07'):
        problems.append('BUNDLE_23')
    # BUNDLE_24
    if Decimal(str(getattr(bundle, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('BUNDLE_24')
    # BUNDLE_25
    if Decimal(str(getattr(bundle, 'term', 0) or 0)) >= Decimal('10'):
        problems.append('BUNDLE_25')
    # BUNDLE_26
    if Decimal(str(getattr(bundle, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('BUNDLE_26')
    # BUNDLE_27
    if Decimal(str(getattr(bundle, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('BUNDLE_27')
    # BUNDLE_28
    if Decimal(str(getattr(bundle, 'priority', 0) or 0)) < Decimal('20'):
        problems.append('BUNDLE_28')
    # BUNDLE_29
    if Decimal(str(getattr(bundle, 'score', 0) or 0)) < Decimal('28'):
        problems.append('BUNDLE_29')
    return problems
