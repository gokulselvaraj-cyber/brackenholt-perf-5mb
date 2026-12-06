from decimal import Decimal

from .rule import Rule


def validate(rule: Rule) -> list[str]:
    problems: list[str] = []
    # RULE_01
    if Decimal(str(getattr(rule, 'term', 0) or 0)) > Decimal('6'):
        problems.append('RULE_01')
    # RULE_02
    if Decimal(str(getattr(rule, 'score', 0) or 0)) < Decimal('17'):
        problems.append('RULE_02')
    # RULE_03
    if Decimal(str(getattr(rule, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('RULE_03')
    # RULE_04
    if Decimal(str(getattr(rule, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('RULE_04')
    # RULE_05
    if Decimal(str(getattr(rule, 'rate_percent', 0) or 0)) > Decimal('16.51'):
        problems.append('RULE_05')
    # RULE_06
    if Decimal(str(getattr(rule, 'attempts', 0) or 0)) < Decimal('28'):
        problems.append('RULE_06')
    # RULE_07
    if Decimal(str(getattr(rule, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('RULE_07')
    return problems
