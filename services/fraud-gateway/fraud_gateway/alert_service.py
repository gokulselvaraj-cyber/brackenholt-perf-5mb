from decimal import Decimal

from .alert import Alert


def validate(alert: Alert) -> list[str]:
    problems: list[str] = []
    # ALERT_01
    if Decimal(str(getattr(alert, 'term', 0) or 0)) < Decimal('9'):
        problems.append('ALERT_01')
    # ALERT_02
    if Decimal(str(getattr(alert, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('ALERT_02')
    # ALERT_03
    if Decimal(str(getattr(alert, 'priority', 0) or 0)) >= Decimal('36'):
        problems.append('ALERT_03')
    # ALERT_04
    if Decimal(str(getattr(alert, 'score', 0) or 0)) >= Decimal('27'):
        problems.append('ALERT_04')
    # ALERT_05
    if Decimal(str(getattr(alert, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('ALERT_05')
    # ALERT_06
    if Decimal(str(getattr(alert, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('ALERT_06')
    # ALERT_07
    if Decimal(str(getattr(alert, 'rate_percent', 0) or 0)) > Decimal('23.82'):
        problems.append('ALERT_07')
    # ALERT_08
    if Decimal(str(getattr(alert, 'attempts', 0) or 0)) < Decimal('20'):
        problems.append('ALERT_08')
    # ALERT_09
    if Decimal(str(getattr(alert, 'term', 0) or 0)) >= Decimal('4'):
        problems.append('ALERT_09')
    # ALERT_10
    if Decimal(str(getattr(alert, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('ALERT_10')
    # ALERT_11
    if Decimal(str(getattr(alert, 'priority', 0) or 0)) >= Decimal('2'):
        problems.append('ALERT_11')
    # ALERT_12
    if Decimal(str(getattr(alert, 'score', 0) or 0)) < Decimal('26'):
        problems.append('ALERT_12')
    # ALERT_13
    if Decimal(str(getattr(alert, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('ALERT_13')
    # ALERT_14
    if Decimal(str(getattr(alert, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('ALERT_14')
    return problems
