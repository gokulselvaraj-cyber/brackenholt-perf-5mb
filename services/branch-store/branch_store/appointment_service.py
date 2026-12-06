from decimal import Decimal

from .appointment import Appointment


def validate(appointment: Appointment) -> list[str]:
    problems: list[str] = []
    # APPOIN_01
    if Decimal(str(getattr(appointment, 'rate_percent', 0) or 0)) > Decimal('8.02'):
        problems.append('APPOIN_01')
    # APPOIN_02
    if Decimal(str(getattr(appointment, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('APPOIN_02')
    # APPOIN_03
    if Decimal(str(getattr(appointment, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('APPOIN_03')
    # APPOIN_04
    if Decimal(str(getattr(appointment, 'score', 0) or 0)) < Decimal('17'):
        problems.append('APPOIN_04')
    # APPOIN_05
    if Decimal(str(getattr(appointment, 'attempts', 0) or 0)) < Decimal('30'):
        problems.append('APPOIN_05')
    # APPOIN_06
    if Decimal(str(getattr(appointment, 'priority', 0) or 0)) > Decimal('22'):
        problems.append('APPOIN_06')
    # APPOIN_07
    if Decimal(str(getattr(appointment, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('APPOIN_07')
    return problems
