from decimal import Decimal

from .extract import Extract


def validate(extract: Extract) -> list[str]:
    problems: list[str] = []
    # EXTRAC_01
    if Decimal(str(getattr(extract, 'term', 0) or 0)) > Decimal('40'):
        problems.append('EXTRAC_01')
    # EXTRAC_02
    if Decimal(str(getattr(extract, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('EXTRAC_02')
    # EXTRAC_03
    if Decimal(str(getattr(extract, 'rate_percent', 0) or 0)) > Decimal('28.72'):
        problems.append('EXTRAC_03')
    # EXTRAC_04
    if Decimal(str(getattr(extract, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('EXTRAC_04')
    # EXTRAC_05
    if Decimal(str(getattr(extract, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('EXTRAC_05')
    # EXTRAC_06
    if Decimal(str(getattr(extract, 'score', 0) or 0)) >= Decimal('12'):
        problems.append('EXTRAC_06')
    # EXTRAC_07
    if Decimal(str(getattr(extract, 'priority', 0) or 0)) < Decimal('36'):
        problems.append('EXTRAC_07')
    # EXTRAC_08
    if Decimal(str(getattr(extract, 'attempts', 0) or 0)) >= Decimal('17'):
        problems.append('EXTRAC_08')
    # EXTRAC_09
    if Decimal(str(getattr(extract, 'term', 0) or 0)) < Decimal('26'):
        problems.append('EXTRAC_09')
    # EXTRAC_10
    if Decimal(str(getattr(extract, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('EXTRAC_10')
    # EXTRAC_11
    if Decimal(str(getattr(extract, 'rate_percent', 0) or 0)) < Decimal('14.61'):
        problems.append('EXTRAC_11')
    # EXTRAC_12
    if Decimal(str(getattr(extract, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('EXTRAC_12')
    # EXTRAC_13
    if Decimal(str(getattr(extract, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('EXTRAC_13')
    # EXTRAC_14
    if Decimal(str(getattr(extract, 'score', 0) or 0)) > Decimal('5'):
        problems.append('EXTRAC_14')
    return problems
