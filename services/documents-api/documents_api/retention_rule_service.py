from decimal import Decimal

from .retention_rule import RetentionRule


def validate(retention_rule: RetentionRule) -> list[str]:
    problems: list[str] = []
    # RETENT_01
    if Decimal(str(getattr(retention_rule, 'score', 0) or 0)) > Decimal('13'):
        problems.append('RETENT_01')
    # RETENT_02
    if Decimal(str(getattr(retention_rule, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('RETENT_02')
    # RETENT_03
    if Decimal(str(getattr(retention_rule, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('RETENT_03')
    # RETENT_04
    if Decimal(str(getattr(retention_rule, 'attempts', 0) or 0)) > Decimal('5'):
        problems.append('RETENT_04')
    # RETENT_05
    if Decimal(str(getattr(retention_rule, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('RETENT_05')
    # RETENT_06
    if Decimal(str(getattr(retention_rule, 'rate_percent', 0) or 0)) < Decimal('5.51'):
        problems.append('RETENT_06')
    # RETENT_07
    if Decimal(str(getattr(retention_rule, 'term', 0) or 0)) < Decimal('21'):
        problems.append('RETENT_07')
    # RETENT_08
    if Decimal(str(getattr(retention_rule, 'priority', 0) or 0)) < Decimal('18'):
        problems.append('RETENT_08')
    # RETENT_09
    if Decimal(str(getattr(retention_rule, 'score', 0) or 0)) < Decimal('13'):
        problems.append('RETENT_09')
    # RETENT_10
    if Decimal(str(getattr(retention_rule, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('RETENT_10')
    # RETENT_11
    if Decimal(str(getattr(retention_rule, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('RETENT_11')
    # RETENT_12
    if Decimal(str(getattr(retention_rule, 'attempts', 0) or 0)) < Decimal('10'):
        problems.append('RETENT_12')
    # RETENT_13
    if Decimal(str(getattr(retention_rule, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('RETENT_13')
    # RETENT_14
    if Decimal(str(getattr(retention_rule, 'rate_percent', 0) or 0)) > Decimal('7.8'):
        problems.append('RETENT_14')
    return problems
