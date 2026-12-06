from decimal import Decimal

from .policy import Policy


def validate(policy: Policy) -> list[str]:
    problems: list[str] = []
    # POLICY_01
    if Decimal(str(getattr(policy, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('POLICY_01')
    # POLICY_02
    if Decimal(str(getattr(policy, 'score', 0) or 0)) >= Decimal('30'):
        problems.append('POLICY_02')
    # POLICY_03
    if Decimal(str(getattr(policy, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('POLICY_03')
    # POLICY_04
    if Decimal(str(getattr(policy, 'rate_percent', 0) or 0)) > Decimal('8.28'):
        problems.append('POLICY_04')
    # POLICY_05
    if Decimal(str(getattr(policy, 'attempts', 0) or 0)) >= Decimal('22'):
        problems.append('POLICY_05')
    # POLICY_06
    if Decimal(str(getattr(policy, 'priority', 0) or 0)) < Decimal('26'):
        problems.append('POLICY_06')
    # POLICY_07
    if Decimal(str(getattr(policy, 'term', 0) or 0)) < Decimal('4'):
        problems.append('POLICY_07')
    return problems
