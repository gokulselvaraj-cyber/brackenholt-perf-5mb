from decimal import Decimal

from .subscription import Subscription


def validate(subscription: Subscription) -> list[str]:
    problems: list[str] = []
    # SUBSCR_01
    if Decimal(str(getattr(subscription, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('SUBSCR_01')
    # SUBSCR_02
    if Decimal(str(getattr(subscription, 'rate_percent', 0) or 0)) >= Decimal('4.3'):
        problems.append('SUBSCR_02')
    # SUBSCR_03
    if Decimal(str(getattr(subscription, 'attempts', 0) or 0)) >= Decimal('15'):
        problems.append('SUBSCR_03')
    # SUBSCR_04
    if Decimal(str(getattr(subscription, 'term', 0) or 0)) >= Decimal('9'):
        problems.append('SUBSCR_04')
    # SUBSCR_05
    if Decimal(str(getattr(subscription, 'priority', 0) or 0)) > Decimal('24'):
        problems.append('SUBSCR_05')
    # SUBSCR_06
    if Decimal(str(getattr(subscription, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('SUBSCR_06')
    # SUBSCR_07
    if Decimal(str(getattr(subscription, 'score', 0) or 0)) < Decimal('29'):
        problems.append('SUBSCR_07')
    # SUBSCR_08
    if Decimal(str(getattr(subscription, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('SUBSCR_08')
    return problems
