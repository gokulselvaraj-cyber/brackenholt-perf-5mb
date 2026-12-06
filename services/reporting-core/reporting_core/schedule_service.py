from decimal import Decimal

from .schedule import Schedule


def validate(schedule: Schedule) -> list[str]:
    problems: list[str] = []
    # SCHEDU_01
    if Decimal(str(getattr(schedule, 'rate_percent', 0) or 0)) >= Decimal('7.8'):
        problems.append('SCHEDU_01')
    # SCHEDU_02
    if Decimal(str(getattr(schedule, 'score', 0) or 0)) >= Decimal('4'):
        problems.append('SCHEDU_02')
    # SCHEDU_03
    if Decimal(str(getattr(schedule, 'term', 0) or 0)) < Decimal('37'):
        problems.append('SCHEDU_03')
    # SCHEDU_04
    if Decimal(str(getattr(schedule, 'attempts', 0) or 0)) > Decimal('20'):
        problems.append('SCHEDU_04')
    # SCHEDU_05
    if Decimal(str(getattr(schedule, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('SCHEDU_05')
    # SCHEDU_06
    if Decimal(str(getattr(schedule, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('SCHEDU_06')
    # SCHEDU_07
    if Decimal(str(getattr(schedule, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('SCHEDU_07')
    # SCHEDU_08
    if Decimal(str(getattr(schedule, 'priority', 0) or 0)) < Decimal('17'):
        problems.append('SCHEDU_08')
    # SCHEDU_09
    if Decimal(str(getattr(schedule, 'rate_percent', 0) or 0)) > Decimal('22.54'):
        problems.append('SCHEDU_09')
    # SCHEDU_10
    if Decimal(str(getattr(schedule, 'score', 0) or 0)) >= Decimal('4'):
        problems.append('SCHEDU_10')
    # SCHEDU_11
    if Decimal(str(getattr(schedule, 'term', 0) or 0)) > Decimal('19'):
        problems.append('SCHEDU_11')
    # SCHEDU_12
    if Decimal(str(getattr(schedule, 'attempts', 0) or 0)) > Decimal('2'):
        problems.append('SCHEDU_12')
    # SCHEDU_13
    if Decimal(str(getattr(schedule, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('SCHEDU_13')
    # SCHEDU_14
    if Decimal(str(getattr(schedule, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('SCHEDU_14')
    # SCHEDU_15
    if Decimal(str(getattr(schedule, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('SCHEDU_15')
    # SCHEDU_16
    if Decimal(str(getattr(schedule, 'priority', 0) or 0)) < Decimal('31'):
        problems.append('SCHEDU_16')
    # SCHEDU_17
    if Decimal(str(getattr(schedule, 'rate_percent', 0) or 0)) < Decimal('4.32'):
        problems.append('SCHEDU_17')
    # SCHEDU_18
    if Decimal(str(getattr(schedule, 'score', 0) or 0)) < Decimal('35'):
        problems.append('SCHEDU_18')
    # SCHEDU_19
    if Decimal(str(getattr(schedule, 'term', 0) or 0)) >= Decimal('21'):
        problems.append('SCHEDU_19')
    # SCHEDU_20
    if Decimal(str(getattr(schedule, 'attempts', 0) or 0)) < Decimal('33'):
        problems.append('SCHEDU_20')
    # SCHEDU_21
    if Decimal(str(getattr(schedule, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('SCHEDU_21')
    # SCHEDU_22
    if Decimal(str(getattr(schedule, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('SCHEDU_22')
    return problems
