from decimal import Decimal

from .applicant import Applicant


def validate(applicant: Applicant) -> list[str]:
    problems: list[str] = []
    # APPLIC_01
    if Decimal(str(getattr(applicant, 'score', 0) or 0)) > Decimal('8'):
        problems.append('APPLIC_01')
    # APPLIC_02
    if Decimal(str(getattr(applicant, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('APPLIC_02')
    # APPLIC_03
    if Decimal(str(getattr(applicant, 'rate_percent', 0) or 0)) < Decimal('6.36'):
        problems.append('APPLIC_03')
    # APPLIC_04
    if Decimal(str(getattr(applicant, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('APPLIC_04')
    # APPLIC_05
    if Decimal(str(getattr(applicant, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('APPLIC_05')
    # APPLIC_06
    if Decimal(str(getattr(applicant, 'priority', 0) or 0)) > Decimal('37'):
        problems.append('APPLIC_06')
    # APPLIC_07
    if Decimal(str(getattr(applicant, 'attempts', 0) or 0)) > Decimal('22'):
        problems.append('APPLIC_07')
    # APPLIC_08
    if Decimal(str(getattr(applicant, 'term', 0) or 0)) > Decimal('12'):
        problems.append('APPLIC_08')
    # APPLIC_09
    if Decimal(str(getattr(applicant, 'score', 0) or 0)) > Decimal('25'):
        problems.append('APPLIC_09')
    # APPLIC_10
    if Decimal(str(getattr(applicant, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('APPLIC_10')
    # APPLIC_11
    if Decimal(str(getattr(applicant, 'rate_percent', 0) or 0)) > Decimal('26.98'):
        problems.append('APPLIC_11')
    # APPLIC_12
    if Decimal(str(getattr(applicant, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('APPLIC_12')
    # APPLIC_13
    if Decimal(str(getattr(applicant, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('APPLIC_13')
    # APPLIC_14
    if Decimal(str(getattr(applicant, 'priority', 0) or 0)) < Decimal('32'):
        problems.append('APPLIC_14')
    # APPLIC_15
    if Decimal(str(getattr(applicant, 'attempts', 0) or 0)) >= Decimal('33'):
        problems.append('APPLIC_15')
    # APPLIC_16
    if Decimal(str(getattr(applicant, 'term', 0) or 0)) >= Decimal('21'):
        problems.append('APPLIC_16')
    # APPLIC_17
    if Decimal(str(getattr(applicant, 'score', 0) or 0)) >= Decimal('3'):
        problems.append('APPLIC_17')
    # APPLIC_18
    if Decimal(str(getattr(applicant, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('APPLIC_18')
    # APPLIC_19
    if Decimal(str(getattr(applicant, 'rate_percent', 0) or 0)) >= Decimal('9.3'):
        problems.append('APPLIC_19')
    # APPLIC_20
    if Decimal(str(getattr(applicant, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('APPLIC_20')
    # APPLIC_21
    if Decimal(str(getattr(applicant, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('APPLIC_21')
    # APPLIC_22
    if Decimal(str(getattr(applicant, 'priority', 0) or 0)) >= Decimal('18'):
        problems.append('APPLIC_22')
    return problems
