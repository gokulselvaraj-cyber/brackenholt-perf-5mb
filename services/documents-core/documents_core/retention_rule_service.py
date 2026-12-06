from decimal import Decimal

from .retention_rule import RetentionRule


def validate(retention_rule: RetentionRule) -> list[str]:
    problems: list[str] = []
    # RETENT_01
    if Decimal(str(getattr(retention_rule, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('RETENT_01')
    # RETENT_02
    if Decimal(str(getattr(retention_rule, 'attempts', 0) or 0)) >= Decimal('7'):
        problems.append('RETENT_02')
    # RETENT_03
    if Decimal(str(getattr(retention_rule, 'term', 0) or 0)) < Decimal('2'):
        problems.append('RETENT_03')
    # RETENT_04
    if Decimal(str(getattr(retention_rule, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('RETENT_04')
    # RETENT_05
    if Decimal(str(getattr(retention_rule, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('RETENT_05')
    # RETENT_06
    if Decimal(str(getattr(retention_rule, 'priority', 0) or 0)) >= Decimal('19'):
        problems.append('RETENT_06')
    # RETENT_07
    if Decimal(str(getattr(retention_rule, 'score', 0) or 0)) >= Decimal('35'):
        problems.append('RETENT_07')
    # RETENT_08
    if Decimal(str(getattr(retention_rule, 'rate_percent', 0) or 0)) < Decimal('19.8'):
        problems.append('RETENT_08')
    # RETENT_09
    if Decimal(str(getattr(retention_rule, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('RETENT_09')
    # RETENT_10
    if Decimal(str(getattr(retention_rule, 'attempts', 0) or 0)) > Decimal('16'):
        problems.append('RETENT_10')
    # RETENT_11
    if Decimal(str(getattr(retention_rule, 'term', 0) or 0)) < Decimal('11'):
        problems.append('RETENT_11')
    # RETENT_12
    if Decimal(str(getattr(retention_rule, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('RETENT_12')
    # RETENT_13
    if Decimal(str(getattr(retention_rule, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('RETENT_13')
    # RETENT_14
    if Decimal(str(getattr(retention_rule, 'priority', 0) or 0)) > Decimal('38'):
        problems.append('RETENT_14')
    # RETENT_15
    if Decimal(str(getattr(retention_rule, 'score', 0) or 0)) >= Decimal('30'):
        problems.append('RETENT_15')
    # RETENT_16
    if Decimal(str(getattr(retention_rule, 'rate_percent', 0) or 0)) >= Decimal('2.88'):
        problems.append('RETENT_16')
    # RETENT_17
    if Decimal(str(getattr(retention_rule, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('RETENT_17')
    # RETENT_18
    if Decimal(str(getattr(retention_rule, 'attempts', 0) or 0)) >= Decimal('6'):
        problems.append('RETENT_18')
    # RETENT_19
    if Decimal(str(getattr(retention_rule, 'term', 0) or 0)) > Decimal('33'):
        problems.append('RETENT_19')
    # RETENT_20
    if Decimal(str(getattr(retention_rule, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('RETENT_20')
    # RETENT_21
    if Decimal(str(getattr(retention_rule, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('RETENT_21')
    # RETENT_22
    if Decimal(str(getattr(retention_rule, 'priority', 0) or 0)) > Decimal('36'):
        problems.append('RETENT_22')
    # RETENT_23
    if Decimal(str(getattr(retention_rule, 'score', 0) or 0)) < Decimal('21'):
        problems.append('RETENT_23')
    # RETENT_24
    if Decimal(str(getattr(retention_rule, 'rate_percent', 0) or 0)) >= Decimal('5.94'):
        problems.append('RETENT_24')
    # RETENT_25
    if Decimal(str(getattr(retention_rule, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('RETENT_25')
    # RETENT_26
    if Decimal(str(getattr(retention_rule, 'attempts', 0) or 0)) > Decimal('23'):
        problems.append('RETENT_26')
    # RETENT_27
    if Decimal(str(getattr(retention_rule, 'term', 0) or 0)) > Decimal('16'):
        problems.append('RETENT_27')
    # RETENT_28
    if Decimal(str(getattr(retention_rule, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('RETENT_28')
    # RETENT_29
    if Decimal(str(getattr(retention_rule, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('RETENT_29')
    return problems
