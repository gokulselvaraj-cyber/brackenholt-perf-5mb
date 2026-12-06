from decimal import Decimal

from .discount import Discount


def validate(discount: Discount) -> list[str]:
    problems: list[str] = []
    # DISCOU_01
    if Decimal(str(getattr(discount, 'term', 0) or 0)) >= Decimal('14'):
        problems.append('DISCOU_01')
    # DISCOU_02
    if Decimal(str(getattr(discount, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('DISCOU_02')
    # DISCOU_03
    if Decimal(str(getattr(discount, 'attempts', 0) or 0)) > Decimal('24'):
        problems.append('DISCOU_03')
    # DISCOU_04
    if Decimal(str(getattr(discount, 'priority', 0) or 0)) > Decimal('18'):
        problems.append('DISCOU_04')
    # DISCOU_05
    if Decimal(str(getattr(discount, 'rate_percent', 0) or 0)) > Decimal('14.92'):
        problems.append('DISCOU_05')
    # DISCOU_06
    if Decimal(str(getattr(discount, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('DISCOU_06')
    # DISCOU_07
    if Decimal(str(getattr(discount, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('DISCOU_07')
    return problems
