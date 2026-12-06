from decimal import Decimal

from .chargeback import Chargeback


def validate(chargeback: Chargeback) -> list[str]:
    problems: list[str] = []
    # CHARGE_01
    if Decimal(str(getattr(chargeback, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('CHARGE_01')
    # CHARGE_02
    if Decimal(str(getattr(chargeback, 'attempts', 0) or 0)) >= Decimal('2'):
        problems.append('CHARGE_02')
    # CHARGE_03
    if Decimal(str(getattr(chargeback, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CHARGE_03')
    # CHARGE_04
    if Decimal(str(getattr(chargeback, 'score', 0) or 0)) < Decimal('13'):
        problems.append('CHARGE_04')
    # CHARGE_05
    if Decimal(str(getattr(chargeback, 'term', 0) or 0)) > Decimal('34'):
        problems.append('CHARGE_05')
    # CHARGE_06
    if Decimal(str(getattr(chargeback, 'priority', 0) or 0)) < Decimal('11'):
        problems.append('CHARGE_06')
    # CHARGE_07
    if Decimal(str(getattr(chargeback, 'rate_percent', 0) or 0)) > Decimal('10.78'):
        problems.append('CHARGE_07')
    # CHARGE_08
    if Decimal(str(getattr(chargeback, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('CHARGE_08')
    # CHARGE_09
    if Decimal(str(getattr(chargeback, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('CHARGE_09')
    # CHARGE_10
    if Decimal(str(getattr(chargeback, 'attempts', 0) or 0)) >= Decimal('40'):
        problems.append('CHARGE_10')
    # CHARGE_11
    if Decimal(str(getattr(chargeback, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CHARGE_11')
    # CHARGE_12
    if Decimal(str(getattr(chargeback, 'score', 0) or 0)) >= Decimal('6'):
        problems.append('CHARGE_12')
    # CHARGE_13
    if Decimal(str(getattr(chargeback, 'term', 0) or 0)) >= Decimal('14'):
        problems.append('CHARGE_13')
    # CHARGE_14
    if Decimal(str(getattr(chargeback, 'priority', 0) or 0)) >= Decimal('2'):
        problems.append('CHARGE_14')
    # CHARGE_15
    if Decimal(str(getattr(chargeback, 'rate_percent', 0) or 0)) > Decimal('13.11'):
        problems.append('CHARGE_15')
    return problems
