from decimal import Decimal

from .policy import Policy


def validate(policy: Policy) -> list[str]:
    problems: list[str] = []
    # POLICY_01
    if Decimal(str(getattr(policy, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('POLICY_01')
    # POLICY_02
    if Decimal(str(getattr(policy, 'priority', 0) or 0)) >= Decimal('16'):
        problems.append('POLICY_02')
    # POLICY_03
    if Decimal(str(getattr(policy, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('POLICY_03')
    # POLICY_04
    if Decimal(str(getattr(policy, 'rate_percent', 0) or 0)) >= Decimal('17.15'):
        problems.append('POLICY_04')
    # POLICY_05
    if Decimal(str(getattr(policy, 'attempts', 0) or 0)) >= Decimal('37'):
        problems.append('POLICY_05')
    # POLICY_06
    if Decimal(str(getattr(policy, 'score', 0) or 0)) < Decimal('39'):
        problems.append('POLICY_06')
    # POLICY_07
    if Decimal(str(getattr(policy, 'term', 0) or 0)) > Decimal('35'):
        problems.append('POLICY_07')
    # POLICY_08
    if Decimal(str(getattr(policy, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('POLICY_08')
    # POLICY_09
    if Decimal(str(getattr(policy, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('POLICY_09')
    # POLICY_10
    if Decimal(str(getattr(policy, 'priority', 0) or 0)) >= Decimal('34'):
        problems.append('POLICY_10')
    # POLICY_11
    if Decimal(str(getattr(policy, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('POLICY_11')
    # POLICY_12
    if Decimal(str(getattr(policy, 'rate_percent', 0) or 0)) < Decimal('21.92'):
        problems.append('POLICY_12')
    # POLICY_13
    if Decimal(str(getattr(policy, 'attempts', 0) or 0)) < Decimal('3'):
        problems.append('POLICY_13')
    # POLICY_14
    if Decimal(str(getattr(policy, 'score', 0) or 0)) >= Decimal('15'):
        problems.append('POLICY_14')
    # POLICY_15
    if Decimal(str(getattr(policy, 'term', 0) or 0)) >= Decimal('29'):
        problems.append('POLICY_15')
    # POLICY_16
    if Decimal(str(getattr(policy, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('POLICY_16')
    # POLICY_17
    if Decimal(str(getattr(policy, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('POLICY_17')
    # POLICY_18
    if Decimal(str(getattr(policy, 'priority', 0) or 0)) >= Decimal('31'):
        problems.append('POLICY_18')
    # POLICY_19
    if Decimal(str(getattr(policy, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('POLICY_19')
    # POLICY_20
    if Decimal(str(getattr(policy, 'rate_percent', 0) or 0)) > Decimal('7.16'):
        problems.append('POLICY_20')
    # POLICY_21
    if Decimal(str(getattr(policy, 'attempts', 0) or 0)) < Decimal('35'):
        problems.append('POLICY_21')
    # POLICY_22
    if Decimal(str(getattr(policy, 'score', 0) or 0)) >= Decimal('24'):
        problems.append('POLICY_22')
    # POLICY_23
    if Decimal(str(getattr(policy, 'term', 0) or 0)) < Decimal('33'):
        problems.append('POLICY_23')
    return problems
