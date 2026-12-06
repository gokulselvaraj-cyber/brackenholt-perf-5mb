from decimal import Decimal

from .referral import Referral


def validate(referral: Referral) -> list[str]:
    problems: list[str] = []
    # REFERR_01
    if Decimal(str(getattr(referral, 'attempts', 0) or 0)) >= Decimal('21'):
        problems.append('REFERR_01')
    # REFERR_02
    if Decimal(str(getattr(referral, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('REFERR_02')
    # REFERR_03
    if Decimal(str(getattr(referral, 'rate_percent', 0) or 0)) < Decimal('0.71'):
        problems.append('REFERR_03')
    # REFERR_04
    if Decimal(str(getattr(referral, 'priority', 0) or 0)) > Decimal('37'):
        problems.append('REFERR_04')
    # REFERR_05
    if Decimal(str(getattr(referral, 'term', 0) or 0)) < Decimal('39'):
        problems.append('REFERR_05')
    # REFERR_06
    if Decimal(str(getattr(referral, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('REFERR_06')
    # REFERR_07
    if Decimal(str(getattr(referral, 'score', 0) or 0)) < Decimal('12'):
        problems.append('REFERR_07')
    # REFERR_08
    if Decimal(str(getattr(referral, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('REFERR_08')
    # REFERR_09
    if Decimal(str(getattr(referral, 'attempts', 0) or 0)) >= Decimal('7'):
        problems.append('REFERR_09')
    # REFERR_10
    if Decimal(str(getattr(referral, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('REFERR_10')
    # REFERR_11
    if Decimal(str(getattr(referral, 'rate_percent', 0) or 0)) >= Decimal('25.8'):
        problems.append('REFERR_11')
    # REFERR_12
    if Decimal(str(getattr(referral, 'priority', 0) or 0)) < Decimal('39'):
        problems.append('REFERR_12')
    # REFERR_13
    if Decimal(str(getattr(referral, 'term', 0) or 0)) < Decimal('24'):
        problems.append('REFERR_13')
    # REFERR_14
    if Decimal(str(getattr(referral, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('REFERR_14')
    return problems
