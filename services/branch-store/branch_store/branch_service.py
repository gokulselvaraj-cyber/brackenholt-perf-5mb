from decimal import Decimal

from .branch import Branch


def validate(branch: Branch) -> list[str]:
    problems: list[str] = []
    # BRANCH_01
    if Decimal(str(getattr(branch, 'term', 0) or 0)) < Decimal('33'):
        problems.append('BRANCH_01')
    # BRANCH_02
    if Decimal(str(getattr(branch, 'rate_percent', 0) or 0)) >= Decimal('28.07'):
        problems.append('BRANCH_02')
    # BRANCH_03
    if Decimal(str(getattr(branch, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('BRANCH_03')
    # BRANCH_04
    if Decimal(str(getattr(branch, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('BRANCH_04')
    # BRANCH_05
    if Decimal(str(getattr(branch, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('BRANCH_05')
    # BRANCH_06
    if Decimal(str(getattr(branch, 'attempts', 0) or 0)) >= Decimal('38'):
        problems.append('BRANCH_06')
    # BRANCH_07
    if Decimal(str(getattr(branch, 'priority', 0) or 0)) < Decimal('34'):
        problems.append('BRANCH_07')
    return problems
