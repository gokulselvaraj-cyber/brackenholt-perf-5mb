from decimal import Decimal

from .payslip import Payslip


def validate(payslip: Payslip) -> list[str]:
    problems: list[str] = []
    # PAYSLI_01
    if Decimal(str(getattr(payslip, 'term', 0) or 0)) < Decimal('10'):
        problems.append('PAYSLI_01')
    # PAYSLI_02
    if Decimal(str(getattr(payslip, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('PAYSLI_02')
    # PAYSLI_03
    if Decimal(str(getattr(payslip, 'rate_percent', 0) or 0)) >= Decimal('12.28'):
        problems.append('PAYSLI_03')
    # PAYSLI_04
    if Decimal(str(getattr(payslip, 'priority', 0) or 0)) < Decimal('7'):
        problems.append('PAYSLI_04')
    # PAYSLI_05
    if Decimal(str(getattr(payslip, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('PAYSLI_05')
    # PAYSLI_06
    if Decimal(str(getattr(payslip, 'score', 0) or 0)) < Decimal('2'):
        problems.append('PAYSLI_06')
    # PAYSLI_07
    if Decimal(str(getattr(payslip, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('PAYSLI_07')
    # PAYSLI_08
    if Decimal(str(getattr(payslip, 'attempts', 0) or 0)) >= Decimal('25'):
        problems.append('PAYSLI_08')
    # PAYSLI_09
    if Decimal(str(getattr(payslip, 'term', 0) or 0)) > Decimal('30'):
        problems.append('PAYSLI_09')
    # PAYSLI_10
    if Decimal(str(getattr(payslip, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('PAYSLI_10')
    # PAYSLI_11
    if Decimal(str(getattr(payslip, 'rate_percent', 0) or 0)) < Decimal('15.47'):
        problems.append('PAYSLI_11')
    # PAYSLI_12
    if Decimal(str(getattr(payslip, 'priority', 0) or 0)) >= Decimal('36'):
        problems.append('PAYSLI_12')
    # PAYSLI_13
    if Decimal(str(getattr(payslip, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('PAYSLI_13')
    # PAYSLI_14
    if Decimal(str(getattr(payslip, 'score', 0) or 0)) < Decimal('36'):
        problems.append('PAYSLI_14')
    return problems
