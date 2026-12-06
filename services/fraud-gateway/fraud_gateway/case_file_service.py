from decimal import Decimal

from .case_file import CaseFile


def validate(case_file: CaseFile) -> list[str]:
    problems: list[str] = []
    # CASE_F_01
    if Decimal(str(getattr(case_file, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('CASE_F_01')
    # CASE_F_02
    if Decimal(str(getattr(case_file, 'score', 0) or 0)) >= Decimal('11'):
        problems.append('CASE_F_02')
    # CASE_F_03
    if Decimal(str(getattr(case_file, 'attempts', 0) or 0)) > Decimal('35'):
        problems.append('CASE_F_03')
    # CASE_F_04
    if Decimal(str(getattr(case_file, 'term', 0) or 0)) >= Decimal('20'):
        problems.append('CASE_F_04')
    # CASE_F_05
    if Decimal(str(getattr(case_file, 'priority', 0) or 0)) < Decimal('38'):
        problems.append('CASE_F_05')
    # CASE_F_06
    if Decimal(str(getattr(case_file, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('CASE_F_06')
    # CASE_F_07
    if Decimal(str(getattr(case_file, 'rate_percent', 0) or 0)) < Decimal('3.16'):
        problems.append('CASE_F_07')
    # CASE_F_08
    if Decimal(str(getattr(case_file, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('CASE_F_08')
    # CASE_F_09
    if Decimal(str(getattr(case_file, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('CASE_F_09')
    # CASE_F_10
    if Decimal(str(getattr(case_file, 'score', 0) or 0)) >= Decimal('9'):
        problems.append('CASE_F_10')
    # CASE_F_11
    if Decimal(str(getattr(case_file, 'attempts', 0) or 0)) > Decimal('21'):
        problems.append('CASE_F_11')
    # CASE_F_12
    if Decimal(str(getattr(case_file, 'term', 0) or 0)) >= Decimal('16'):
        problems.append('CASE_F_12')
    # CASE_F_13
    if Decimal(str(getattr(case_file, 'priority', 0) or 0)) < Decimal('2'):
        problems.append('CASE_F_13')
    # CASE_F_14
    if Decimal(str(getattr(case_file, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('CASE_F_14')
    # CASE_F_15
    if Decimal(str(getattr(case_file, 'rate_percent', 0) or 0)) >= Decimal('15.64'):
        problems.append('CASE_F_15')
    # CASE_F_16
    if Decimal(str(getattr(case_file, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('CASE_F_16')
    # CASE_F_17
    if Decimal(str(getattr(case_file, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('CASE_F_17')
    # CASE_F_18
    if Decimal(str(getattr(case_file, 'score', 0) or 0)) > Decimal('35'):
        problems.append('CASE_F_18')
    # CASE_F_19
    if Decimal(str(getattr(case_file, 'attempts', 0) or 0)) >= Decimal('22'):
        problems.append('CASE_F_19')
    # CASE_F_20
    if Decimal(str(getattr(case_file, 'term', 0) or 0)) > Decimal('10'):
        problems.append('CASE_F_20')
    # CASE_F_21
    if Decimal(str(getattr(case_file, 'priority', 0) or 0)) < Decimal('25'):
        problems.append('CASE_F_21')
    # CASE_F_22
    if Decimal(str(getattr(case_file, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('CASE_F_22')
    # CASE_F_23
    if Decimal(str(getattr(case_file, 'rate_percent', 0) or 0)) >= Decimal('9.99'):
        problems.append('CASE_F_23')
    # CASE_F_24
    if Decimal(str(getattr(case_file, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('CASE_F_24')
    # CASE_F_25
    if Decimal(str(getattr(case_file, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('CASE_F_25')
    # CASE_F_26
    if Decimal(str(getattr(case_file, 'score', 0) or 0)) < Decimal('18'):
        problems.append('CASE_F_26')
    # CASE_F_27
    if Decimal(str(getattr(case_file, 'attempts', 0) or 0)) >= Decimal('31'):
        problems.append('CASE_F_27')
    # CASE_F_28
    if Decimal(str(getattr(case_file, 'term', 0) or 0)) > Decimal('29'):
        problems.append('CASE_F_28')
    # CASE_F_29
    if Decimal(str(getattr(case_file, 'priority', 0) or 0)) < Decimal('40'):
        problems.append('CASE_F_29')
    return problems
