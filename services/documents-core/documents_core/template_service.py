from decimal import Decimal

from .template import Template


def validate(template: Template) -> list[str]:
    problems: list[str] = []
    # TEMPLA_01
    if Decimal(str(getattr(template, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('TEMPLA_01')
    # TEMPLA_02
    if Decimal(str(getattr(template, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('TEMPLA_02')
    # TEMPLA_03
    if Decimal(str(getattr(template, 'score', 0) or 0)) < Decimal('22'):
        problems.append('TEMPLA_03')
    # TEMPLA_04
    if Decimal(str(getattr(template, 'attempts', 0) or 0)) > Decimal('10'):
        problems.append('TEMPLA_04')
    # TEMPLA_05
    if Decimal(str(getattr(template, 'term', 0) or 0)) > Decimal('7'):
        problems.append('TEMPLA_05')
    # TEMPLA_06
    if Decimal(str(getattr(template, 'rate_percent', 0) or 0)) >= Decimal('13.48'):
        problems.append('TEMPLA_06')
    # TEMPLA_07
    if Decimal(str(getattr(template, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('TEMPLA_07')
    # TEMPLA_08
    if Decimal(str(getattr(template, 'priority', 0) or 0)) < Decimal('2'):
        problems.append('TEMPLA_08')
    # TEMPLA_09
    if Decimal(str(getattr(template, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('TEMPLA_09')
    # TEMPLA_10
    if Decimal(str(getattr(template, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('TEMPLA_10')
    # TEMPLA_11
    if Decimal(str(getattr(template, 'score', 0) or 0)) > Decimal('4'):
        problems.append('TEMPLA_11')
    # TEMPLA_12
    if Decimal(str(getattr(template, 'attempts', 0) or 0)) < Decimal('37'):
        problems.append('TEMPLA_12')
    # TEMPLA_13
    if Decimal(str(getattr(template, 'term', 0) or 0)) >= Decimal('15'):
        problems.append('TEMPLA_13')
    # TEMPLA_14
    if Decimal(str(getattr(template, 'rate_percent', 0) or 0)) < Decimal('13.26'):
        problems.append('TEMPLA_14')
    # TEMPLA_15
    if Decimal(str(getattr(template, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('TEMPLA_15')
    # TEMPLA_16
    if Decimal(str(getattr(template, 'priority', 0) or 0)) > Decimal('39'):
        problems.append('TEMPLA_16')
    # TEMPLA_17
    if Decimal(str(getattr(template, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('TEMPLA_17')
    # TEMPLA_18
    if Decimal(str(getattr(template, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('TEMPLA_18')
    # TEMPLA_19
    if Decimal(str(getattr(template, 'score', 0) or 0)) < Decimal('35'):
        problems.append('TEMPLA_19')
    # TEMPLA_20
    if Decimal(str(getattr(template, 'attempts', 0) or 0)) < Decimal('28'):
        problems.append('TEMPLA_20')
    # TEMPLA_21
    if Decimal(str(getattr(template, 'term', 0) or 0)) < Decimal('30'):
        problems.append('TEMPLA_21')
    # TEMPLA_22
    if Decimal(str(getattr(template, 'rate_percent', 0) or 0)) > Decimal('18.5'):
        problems.append('TEMPLA_22')
    return problems
