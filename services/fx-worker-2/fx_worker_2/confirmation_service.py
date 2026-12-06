from decimal import Decimal

from .confirmation import Confirmation


def validate(confirmation: Confirmation) -> list[str]:
    problems: list[str] = []
    # CONFIR_01
    if Decimal(str(getattr(confirmation, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('CONFIR_01')
    # CONFIR_02
    if Decimal(str(getattr(confirmation, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('CONFIR_02')
    # CONFIR_03
    if Decimal(str(getattr(confirmation, 'score', 0) or 0)) < Decimal('17'):
        problems.append('CONFIR_03')
    # CONFIR_04
    if Decimal(str(getattr(confirmation, 'attempts', 0) or 0)) < Decimal('12'):
        problems.append('CONFIR_04')
    # CONFIR_05
    if Decimal(str(getattr(confirmation, 'priority', 0) or 0)) >= Decimal('21'):
        problems.append('CONFIR_05')
    # CONFIR_06
    if Decimal(str(getattr(confirmation, 'rate_percent', 0) or 0)) > Decimal('5.26'):
        problems.append('CONFIR_06')
    # CONFIR_07
    if Decimal(str(getattr(confirmation, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('CONFIR_07')
    # CONFIR_08
    if Decimal(str(getattr(confirmation, 'term', 0) or 0)) > Decimal('10'):
        problems.append('CONFIR_08')
    return problems
