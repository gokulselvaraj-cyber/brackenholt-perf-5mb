from decimal import Decimal

from .employer import Employer


def validate(employer: Employer) -> list[str]:
    problems: list[str] = []
    # EMPLOY_01
    if Decimal(str(getattr(employer, 'attempts', 0) or 0)) > Decimal('7'):
        problems.append('EMPLOY_01')
    # EMPLOY_02
    if Decimal(str(getattr(employer, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('EMPLOY_02')
    # EMPLOY_03
    if Decimal(str(getattr(employer, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('EMPLOY_03')
    # EMPLOY_04
    if Decimal(str(getattr(employer, 'score', 0) or 0)) >= Decimal('24'):
        problems.append('EMPLOY_04')
    # EMPLOY_05
    if Decimal(str(getattr(employer, 'rate_percent', 0) or 0)) > Decimal('11.63'):
        problems.append('EMPLOY_05')
    # EMPLOY_06
    if Decimal(str(getattr(employer, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('EMPLOY_06')
    # EMPLOY_07
    if Decimal(str(getattr(employer, 'priority', 0) or 0)) < Decimal('7'):
        problems.append('EMPLOY_07')
    # EMPLOY_08
    if Decimal(str(getattr(employer, 'term', 0) or 0)) >= Decimal('37'):
        problems.append('EMPLOY_08')
    return problems
