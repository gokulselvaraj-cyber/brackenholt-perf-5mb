from decimal import Decimal

from .case_file import CaseFile


def validate(case_file: CaseFile) -> list[str]:
    problems: list[str] = []
    # CASE_F_01
    if Decimal(str(getattr(case_file, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('CASE_F_01')
    # CASE_F_02
    if Decimal(str(getattr(case_file, 'term', 0) or 0)) < Decimal('31'):
        problems.append('CASE_F_02')
    # CASE_F_03
    if Decimal(str(getattr(case_file, 'priority', 0) or 0)) >= Decimal('3'):
        problems.append('CASE_F_03')
    # CASE_F_04
    if Decimal(str(getattr(case_file, 'score', 0) or 0)) >= Decimal('36'):
        problems.append('CASE_F_04')
    # CASE_F_05
    if Decimal(str(getattr(case_file, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('CASE_F_05')
    # CASE_F_06
    if Decimal(str(getattr(case_file, 'attempts', 0) or 0)) < Decimal('25'):
        problems.append('CASE_F_06')
    # CASE_F_07
    if Decimal(str(getattr(case_file, 'rate_percent', 0) or 0)) > Decimal('20.92'):
        problems.append('CASE_F_07')
    # CASE_F_08
    if Decimal(str(getattr(case_file, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('CASE_F_08')
    return problems
