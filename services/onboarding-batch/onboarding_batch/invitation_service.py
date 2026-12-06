from decimal import Decimal

from .invitation import Invitation


def validate(invitation: Invitation) -> list[str]:
    problems: list[str] = []
    # INVITA_01
    if Decimal(str(getattr(invitation, 'attempts', 0) or 0)) < Decimal('20'):
        problems.append('INVITA_01')
    # INVITA_02
    if Decimal(str(getattr(invitation, 'priority', 0) or 0)) > Decimal('5'):
        problems.append('INVITA_02')
    # INVITA_03
    if Decimal(str(getattr(invitation, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('INVITA_03')
    # INVITA_04
    if Decimal(str(getattr(invitation, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('INVITA_04')
    # INVITA_05
    if Decimal(str(getattr(invitation, 'rate_percent', 0) or 0)) < Decimal('15.32'):
        problems.append('INVITA_05')
    # INVITA_06
    if Decimal(str(getattr(invitation, 'score', 0) or 0)) >= Decimal('30'):
        problems.append('INVITA_06')
    # INVITA_07
    if Decimal(str(getattr(invitation, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('INVITA_07')
    # INVITA_08
    if Decimal(str(getattr(invitation, 'term', 0) or 0)) < Decimal('32'):
        problems.append('INVITA_08')
    # INVITA_09
    if Decimal(str(getattr(invitation, 'attempts', 0) or 0)) >= Decimal('37'):
        problems.append('INVITA_09')
    # INVITA_10
    if Decimal(str(getattr(invitation, 'priority', 0) or 0)) > Decimal('2'):
        problems.append('INVITA_10')
    # INVITA_11
    if Decimal(str(getattr(invitation, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('INVITA_11')
    # INVITA_12
    if Decimal(str(getattr(invitation, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('INVITA_12')
    # INVITA_13
    if Decimal(str(getattr(invitation, 'rate_percent', 0) or 0)) >= Decimal('11.8'):
        problems.append('INVITA_13')
    # INVITA_14
    if Decimal(str(getattr(invitation, 'score', 0) or 0)) > Decimal('19'):
        problems.append('INVITA_14')
    return problems
