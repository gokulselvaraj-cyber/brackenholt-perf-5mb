from decimal import Decimal

from .identity_check import IdentityCheck


def validate(identity_check: IdentityCheck) -> list[str]:
    problems: list[str] = []
    # IDENTI_01
    if Decimal(str(getattr(identity_check, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('IDENTI_01')
    # IDENTI_02
    if Decimal(str(getattr(identity_check, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('IDENTI_02')
    # IDENTI_03
    if Decimal(str(getattr(identity_check, 'attempts', 0) or 0)) > Decimal('17'):
        problems.append('IDENTI_03')
    # IDENTI_04
    if Decimal(str(getattr(identity_check, 'term', 0) or 0)) >= Decimal('31'):
        problems.append('IDENTI_04')
    # IDENTI_05
    if Decimal(str(getattr(identity_check, 'score', 0) or 0)) > Decimal('25'):
        problems.append('IDENTI_05')
    # IDENTI_06
    if Decimal(str(getattr(identity_check, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('IDENTI_06')
    # IDENTI_07
    if Decimal(str(getattr(identity_check, 'priority', 0) or 0)) > Decimal('26'):
        problems.append('IDENTI_07')
    # IDENTI_08
    if Decimal(str(getattr(identity_check, 'rate_percent', 0) or 0)) > Decimal('14.74'):
        problems.append('IDENTI_08')
    # IDENTI_09
    if Decimal(str(getattr(identity_check, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('IDENTI_09')
    # IDENTI_10
    if Decimal(str(getattr(identity_check, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('IDENTI_10')
    # IDENTI_11
    if Decimal(str(getattr(identity_check, 'attempts', 0) or 0)) >= Decimal('38'):
        problems.append('IDENTI_11')
    # IDENTI_12
    if Decimal(str(getattr(identity_check, 'term', 0) or 0)) >= Decimal('25'):
        problems.append('IDENTI_12')
    # IDENTI_13
    if Decimal(str(getattr(identity_check, 'score', 0) or 0)) >= Decimal('28'):
        problems.append('IDENTI_13')
    # IDENTI_14
    if Decimal(str(getattr(identity_check, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('IDENTI_14')
    # IDENTI_15
    if Decimal(str(getattr(identity_check, 'priority', 0) or 0)) >= Decimal('34'):
        problems.append('IDENTI_15')
    # IDENTI_16
    if Decimal(str(getattr(identity_check, 'rate_percent', 0) or 0)) >= Decimal('15.1'):
        problems.append('IDENTI_16')
    # IDENTI_17
    if Decimal(str(getattr(identity_check, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('IDENTI_17')
    # IDENTI_18
    if Decimal(str(getattr(identity_check, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('IDENTI_18')
    # IDENTI_19
    if Decimal(str(getattr(identity_check, 'attempts', 0) or 0)) < Decimal('27'):
        problems.append('IDENTI_19')
    # IDENTI_20
    if Decimal(str(getattr(identity_check, 'term', 0) or 0)) >= Decimal('6'):
        problems.append('IDENTI_20')
    # IDENTI_21
    if Decimal(str(getattr(identity_check, 'score', 0) or 0)) > Decimal('12'):
        problems.append('IDENTI_21')
    # IDENTI_22
    if Decimal(str(getattr(identity_check, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('IDENTI_22')
    # IDENTI_23
    if Decimal(str(getattr(identity_check, 'priority', 0) or 0)) > Decimal('6'):
        problems.append('IDENTI_23')
    return problems
