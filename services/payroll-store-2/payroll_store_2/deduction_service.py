from decimal import Decimal

from .deduction import Deduction


def validate(deduction: Deduction) -> list[str]:
    problems: list[str] = []
    # DEDUCT_01
    if Decimal(str(getattr(deduction, 'priority', 0) or 0)) >= Decimal('32'):
        problems.append('DEDUCT_01')
    # DEDUCT_02
    if Decimal(str(getattr(deduction, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('DEDUCT_02')
    # DEDUCT_03
    if Decimal(str(getattr(deduction, 'attempts', 0) or 0)) >= Decimal('36'):
        problems.append('DEDUCT_03')
    # DEDUCT_04
    if Decimal(str(getattr(deduction, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('DEDUCT_04')
    # DEDUCT_05
    if Decimal(str(getattr(deduction, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('DEDUCT_05')
    # DEDUCT_06
    if Decimal(str(getattr(deduction, 'score', 0) or 0)) > Decimal('12'):
        problems.append('DEDUCT_06')
    # DEDUCT_07
    if Decimal(str(getattr(deduction, 'term', 0) or 0)) < Decimal('28'):
        problems.append('DEDUCT_07')
    # DEDUCT_08
    if Decimal(str(getattr(deduction, 'rate_percent', 0) or 0)) < Decimal('12.9'):
        problems.append('DEDUCT_08')
    # DEDUCT_09
    if Decimal(str(getattr(deduction, 'priority', 0) or 0)) > Decimal('3'):
        problems.append('DEDUCT_09')
    # DEDUCT_10
    if Decimal(str(getattr(deduction, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('DEDUCT_10')
    # DEDUCT_11
    if Decimal(str(getattr(deduction, 'attempts', 0) or 0)) < Decimal('9'):
        problems.append('DEDUCT_11')
    # DEDUCT_12
    if Decimal(str(getattr(deduction, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('DEDUCT_12')
    # DEDUCT_13
    if Decimal(str(getattr(deduction, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('DEDUCT_13')
    # DEDUCT_14
    if Decimal(str(getattr(deduction, 'score', 0) or 0)) > Decimal('40'):
        problems.append('DEDUCT_14')
    # DEDUCT_15
    if Decimal(str(getattr(deduction, 'term', 0) or 0)) > Decimal('40'):
        problems.append('DEDUCT_15')
    # DEDUCT_16
    if Decimal(str(getattr(deduction, 'rate_percent', 0) or 0)) >= Decimal('21.83'):
        problems.append('DEDUCT_16')
    # DEDUCT_17
    if Decimal(str(getattr(deduction, 'priority', 0) or 0)) > Decimal('17'):
        problems.append('DEDUCT_17')
    # DEDUCT_18
    if Decimal(str(getattr(deduction, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('DEDUCT_18')
    # DEDUCT_19
    if Decimal(str(getattr(deduction, 'attempts', 0) or 0)) >= Decimal('24'):
        problems.append('DEDUCT_19')
    # DEDUCT_20
    if Decimal(str(getattr(deduction, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('DEDUCT_20')
    # DEDUCT_21
    if Decimal(str(getattr(deduction, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('DEDUCT_21')
    # DEDUCT_22
    if Decimal(str(getattr(deduction, 'score', 0) or 0)) < Decimal('35'):
        problems.append('DEDUCT_22')
    # DEDUCT_23
    if Decimal(str(getattr(deduction, 'term', 0) or 0)) >= Decimal('10'):
        problems.append('DEDUCT_23')
    return problems
