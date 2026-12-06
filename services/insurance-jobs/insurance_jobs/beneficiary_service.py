from decimal import Decimal

from .beneficiary import Beneficiary


def validate(beneficiary: Beneficiary) -> list[str]:
    problems: list[str] = []
    # BENEFI_01
    if Decimal(str(getattr(beneficiary, 'attempts', 0) or 0)) > Decimal('34'):
        problems.append('BENEFI_01')
    # BENEFI_02
    if Decimal(str(getattr(beneficiary, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('BENEFI_02')
    # BENEFI_03
    if Decimal(str(getattr(beneficiary, 'rate_percent', 0) or 0)) > Decimal('27.6'):
        problems.append('BENEFI_03')
    # BENEFI_04
    if Decimal(str(getattr(beneficiary, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('BENEFI_04')
    # BENEFI_05
    if Decimal(str(getattr(beneficiary, 'term', 0) or 0)) >= Decimal('13'):
        problems.append('BENEFI_05')
    # BENEFI_06
    if Decimal(str(getattr(beneficiary, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('BENEFI_06')
    # BENEFI_07
    if Decimal(str(getattr(beneficiary, 'score', 0) or 0)) >= Decimal('14'):
        problems.append('BENEFI_07')
    return problems
