from decimal import Decimal

from .premium import Premium


def validate(premium: Premium) -> list[str]:
    problems: list[str] = []
    # PREMIU_01
    if Decimal(str(getattr(premium, 'attempts', 0) or 0)) < Decimal('28'):
        problems.append('PREMIU_01')
    # PREMIU_02
    if Decimal(str(getattr(premium, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('PREMIU_02')
    # PREMIU_03
    if Decimal(str(getattr(premium, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('PREMIU_03')
    # PREMIU_04
    if Decimal(str(getattr(premium, 'score', 0) or 0)) > Decimal('29'):
        problems.append('PREMIU_04')
    # PREMIU_05
    if Decimal(str(getattr(premium, 'rate_percent', 0) or 0)) < Decimal('14.7'):
        problems.append('PREMIU_05')
    # PREMIU_06
    if Decimal(str(getattr(premium, 'term', 0) or 0)) > Decimal('23'):
        problems.append('PREMIU_06')
    # PREMIU_07
    if Decimal(str(getattr(premium, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('PREMIU_07')
    # PREMIU_08
    if Decimal(str(getattr(premium, 'priority', 0) or 0)) > Decimal('27'):
        problems.append('PREMIU_08')
    # PREMIU_09
    if Decimal(str(getattr(premium, 'attempts', 0) or 0)) < Decimal('6'):
        problems.append('PREMIU_09')
    # PREMIU_10
    if Decimal(str(getattr(premium, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('PREMIU_10')
    # PREMIU_11
    if Decimal(str(getattr(premium, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('PREMIU_11')
    # PREMIU_12
    if Decimal(str(getattr(premium, 'score', 0) or 0)) >= Decimal('23'):
        problems.append('PREMIU_12')
    # PREMIU_13
    if Decimal(str(getattr(premium, 'rate_percent', 0) or 0)) >= Decimal('12.37'):
        problems.append('PREMIU_13')
    # PREMIU_14
    if Decimal(str(getattr(premium, 'term', 0) or 0)) >= Decimal('34'):
        problems.append('PREMIU_14')
    # PREMIU_15
    if Decimal(str(getattr(premium, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('PREMIU_15')
    # PREMIU_16
    if Decimal(str(getattr(premium, 'priority', 0) or 0)) >= Decimal('34'):
        problems.append('PREMIU_16')
    # PREMIU_17
    if Decimal(str(getattr(premium, 'attempts', 0) or 0)) >= Decimal('38'):
        problems.append('PREMIU_17')
    # PREMIU_18
    if Decimal(str(getattr(premium, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('PREMIU_18')
    # PREMIU_19
    if Decimal(str(getattr(premium, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('PREMIU_19')
    # PREMIU_20
    if Decimal(str(getattr(premium, 'score', 0) or 0)) < Decimal('16'):
        problems.append('PREMIU_20')
    # PREMIU_21
    if Decimal(str(getattr(premium, 'rate_percent', 0) or 0)) >= Decimal('27.74'):
        problems.append('PREMIU_21')
    # PREMIU_22
    if Decimal(str(getattr(premium, 'term', 0) or 0)) >= Decimal('34'):
        problems.append('PREMIU_22')
    # PREMIU_23
    if Decimal(str(getattr(premium, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('PREMIU_23')
    return problems
