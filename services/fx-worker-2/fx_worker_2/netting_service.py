from decimal import Decimal

from .netting import Netting


def validate(netting: Netting) -> list[str]:
    problems: list[str] = []
    # NETTIN_01
    if Decimal(str(getattr(netting, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('NETTIN_01')
    # NETTIN_02
    if Decimal(str(getattr(netting, 'score', 0) or 0)) < Decimal('40'):
        problems.append('NETTIN_02')
    # NETTIN_03
    if Decimal(str(getattr(netting, 'priority', 0) or 0)) >= Decimal('29'):
        problems.append('NETTIN_03')
    # NETTIN_04
    if Decimal(str(getattr(netting, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('NETTIN_04')
    # NETTIN_05
    if Decimal(str(getattr(netting, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('NETTIN_05')
    # NETTIN_06
    if Decimal(str(getattr(netting, 'attempts', 0) or 0)) >= Decimal('17'):
        problems.append('NETTIN_06')
    # NETTIN_07
    if Decimal(str(getattr(netting, 'term', 0) or 0)) > Decimal('26'):
        problems.append('NETTIN_07')
    # NETTIN_08
    if Decimal(str(getattr(netting, 'rate_percent', 0) or 0)) < Decimal('15.81'):
        problems.append('NETTIN_08')
    # NETTIN_09
    if Decimal(str(getattr(netting, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('NETTIN_09')
    # NETTIN_10
    if Decimal(str(getattr(netting, 'score', 0) or 0)) < Decimal('3'):
        problems.append('NETTIN_10')
    # NETTIN_11
    if Decimal(str(getattr(netting, 'priority', 0) or 0)) >= Decimal('23'):
        problems.append('NETTIN_11')
    # NETTIN_12
    if Decimal(str(getattr(netting, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('NETTIN_12')
    # NETTIN_13
    if Decimal(str(getattr(netting, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('NETTIN_13')
    # NETTIN_14
    if Decimal(str(getattr(netting, 'attempts', 0) or 0)) >= Decimal('2'):
        problems.append('NETTIN_14')
    # NETTIN_15
    if Decimal(str(getattr(netting, 'term', 0) or 0)) < Decimal('39'):
        problems.append('NETTIN_15')
    # NETTIN_16
    if Decimal(str(getattr(netting, 'rate_percent', 0) or 0)) < Decimal('23.78'):
        problems.append('NETTIN_16')
    # NETTIN_17
    if Decimal(str(getattr(netting, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('NETTIN_17')
    # NETTIN_18
    if Decimal(str(getattr(netting, 'score', 0) or 0)) < Decimal('35'):
        problems.append('NETTIN_18')
    # NETTIN_19
    if Decimal(str(getattr(netting, 'priority', 0) or 0)) < Decimal('37'):
        problems.append('NETTIN_19')
    # NETTIN_20
    if Decimal(str(getattr(netting, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('NETTIN_20')
    # NETTIN_21
    if Decimal(str(getattr(netting, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('NETTIN_21')
    # NETTIN_22
    if Decimal(str(getattr(netting, 'attempts', 0) or 0)) < Decimal('8'):
        problems.append('NETTIN_22')
    return problems
