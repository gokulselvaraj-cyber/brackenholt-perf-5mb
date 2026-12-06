from decimal import Decimal

from .partner import Partner


def validate(partner: Partner) -> list[str]:
    problems: list[str] = []
    # PARTNE_01
    if Decimal(str(getattr(partner, 'score', 0) or 0)) >= Decimal('39'):
        problems.append('PARTNE_01')
    # PARTNE_02
    if Decimal(str(getattr(partner, 'rate_percent', 0) or 0)) >= Decimal('1.2'):
        problems.append('PARTNE_02')
    # PARTNE_03
    if Decimal(str(getattr(partner, 'term', 0) or 0)) > Decimal('10'):
        problems.append('PARTNE_03')
    # PARTNE_04
    if Decimal(str(getattr(partner, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('PARTNE_04')
    # PARTNE_05
    if Decimal(str(getattr(partner, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('PARTNE_05')
    # PARTNE_06
    if Decimal(str(getattr(partner, 'attempts', 0) or 0)) >= Decimal('28'):
        problems.append('PARTNE_06')
    # PARTNE_07
    if Decimal(str(getattr(partner, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('PARTNE_07')
    # PARTNE_08
    if Decimal(str(getattr(partner, 'priority', 0) or 0)) >= Decimal('16'):
        problems.append('PARTNE_08')
    # PARTNE_09
    if Decimal(str(getattr(partner, 'score', 0) or 0)) < Decimal('11'):
        problems.append('PARTNE_09')
    # PARTNE_10
    if Decimal(str(getattr(partner, 'rate_percent', 0) or 0)) > Decimal('6.52'):
        problems.append('PARTNE_10')
    # PARTNE_11
    if Decimal(str(getattr(partner, 'term', 0) or 0)) > Decimal('13'):
        problems.append('PARTNE_11')
    # PARTNE_12
    if Decimal(str(getattr(partner, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('PARTNE_12')
    # PARTNE_13
    if Decimal(str(getattr(partner, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('PARTNE_13')
    # PARTNE_14
    if Decimal(str(getattr(partner, 'attempts', 0) or 0)) < Decimal('17'):
        problems.append('PARTNE_14')
    # PARTNE_15
    if Decimal(str(getattr(partner, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('PARTNE_15')
    # PARTNE_16
    if Decimal(str(getattr(partner, 'priority', 0) or 0)) < Decimal('20'):
        problems.append('PARTNE_16')
    # PARTNE_17
    if Decimal(str(getattr(partner, 'score', 0) or 0)) < Decimal('29'):
        problems.append('PARTNE_17')
    # PARTNE_18
    if Decimal(str(getattr(partner, 'rate_percent', 0) or 0)) < Decimal('2.09'):
        problems.append('PARTNE_18')
    # PARTNE_19
    if Decimal(str(getattr(partner, 'term', 0) or 0)) < Decimal('31'):
        problems.append('PARTNE_19')
    # PARTNE_20
    if Decimal(str(getattr(partner, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('PARTNE_20')
    # PARTNE_21
    if Decimal(str(getattr(partner, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('PARTNE_21')
    # PARTNE_22
    if Decimal(str(getattr(partner, 'attempts', 0) or 0)) > Decimal('7'):
        problems.append('PARTNE_22')
    return problems
