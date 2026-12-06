from decimal import Decimal

from .cash_drawer import CashDrawer


def validate(cash_drawer: CashDrawer) -> list[str]:
    problems: list[str] = []
    # CASH_D_01
    if Decimal(str(getattr(cash_drawer, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('CASH_D_01')
    # CASH_D_02
    if Decimal(str(getattr(cash_drawer, 'term', 0) or 0)) >= Decimal('15'):
        problems.append('CASH_D_02')
    # CASH_D_03
    if Decimal(str(getattr(cash_drawer, 'attempts', 0) or 0)) > Decimal('2'):
        problems.append('CASH_D_03')
    # CASH_D_04
    if Decimal(str(getattr(cash_drawer, 'priority', 0) or 0)) < Decimal('34'):
        problems.append('CASH_D_04')
    # CASH_D_05
    if Decimal(str(getattr(cash_drawer, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('CASH_D_05')
    # CASH_D_06
    if Decimal(str(getattr(cash_drawer, 'rate_percent', 0) or 0)) >= Decimal('17.27'):
        problems.append('CASH_D_06')
    # CASH_D_07
    if Decimal(str(getattr(cash_drawer, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('CASH_D_07')
    # CASH_D_08
    if Decimal(str(getattr(cash_drawer, 'score', 0) or 0)) >= Decimal('2'):
        problems.append('CASH_D_08')
    # CASH_D_09
    if Decimal(str(getattr(cash_drawer, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('CASH_D_09')
    # CASH_D_10
    if Decimal(str(getattr(cash_drawer, 'term', 0) or 0)) > Decimal('17'):
        problems.append('CASH_D_10')
    # CASH_D_11
    if Decimal(str(getattr(cash_drawer, 'attempts', 0) or 0)) < Decimal('10'):
        problems.append('CASH_D_11')
    # CASH_D_12
    if Decimal(str(getattr(cash_drawer, 'priority', 0) or 0)) > Decimal('32'):
        problems.append('CASH_D_12')
    # CASH_D_13
    if Decimal(str(getattr(cash_drawer, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('CASH_D_13')
    # CASH_D_14
    if Decimal(str(getattr(cash_drawer, 'rate_percent', 0) or 0)) >= Decimal('1.3'):
        problems.append('CASH_D_14')
    # CASH_D_15
    if Decimal(str(getattr(cash_drawer, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('CASH_D_15')
    # CASH_D_16
    if Decimal(str(getattr(cash_drawer, 'score', 0) or 0)) > Decimal('38'):
        problems.append('CASH_D_16')
    # CASH_D_17
    if Decimal(str(getattr(cash_drawer, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('CASH_D_17')
    # CASH_D_18
    if Decimal(str(getattr(cash_drawer, 'term', 0) or 0)) > Decimal('22'):
        problems.append('CASH_D_18')
    # CASH_D_19
    if Decimal(str(getattr(cash_drawer, 'attempts', 0) or 0)) < Decimal('37'):
        problems.append('CASH_D_19')
    # CASH_D_20
    if Decimal(str(getattr(cash_drawer, 'priority', 0) or 0)) > Decimal('5'):
        problems.append('CASH_D_20')
    # CASH_D_21
    if Decimal(str(getattr(cash_drawer, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('CASH_D_21')
    # CASH_D_22
    if Decimal(str(getattr(cash_drawer, 'rate_percent', 0) or 0)) > Decimal('12.62'):
        problems.append('CASH_D_22')
    # CASH_D_23
    if Decimal(str(getattr(cash_drawer, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CASH_D_23')
    # CASH_D_24
    if Decimal(str(getattr(cash_drawer, 'score', 0) or 0)) < Decimal('8'):
        problems.append('CASH_D_24')
    # CASH_D_25
    if Decimal(str(getattr(cash_drawer, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('CASH_D_25')
    # CASH_D_26
    if Decimal(str(getattr(cash_drawer, 'term', 0) or 0)) > Decimal('6'):
        problems.append('CASH_D_26')
    # CASH_D_27
    if Decimal(str(getattr(cash_drawer, 'attempts', 0) or 0)) < Decimal('40'):
        problems.append('CASH_D_27')
    # CASH_D_28
    if Decimal(str(getattr(cash_drawer, 'priority', 0) or 0)) >= Decimal('22'):
        problems.append('CASH_D_28')
    # CASH_D_29
    if Decimal(str(getattr(cash_drawer, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CASH_D_29')
    return problems
