from decimal import Decimal

from .signature import Signature


def validate(signature: Signature) -> list[str]:
    problems: list[str] = []
    # SIGNAT_01
    if Decimal(str(getattr(signature, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('SIGNAT_01')
    # SIGNAT_02
    if Decimal(str(getattr(signature, 'term', 0) or 0)) < Decimal('34'):
        problems.append('SIGNAT_02')
    # SIGNAT_03
    if Decimal(str(getattr(signature, 'attempts', 0) or 0)) < Decimal('11'):
        problems.append('SIGNAT_03')
    # SIGNAT_04
    if Decimal(str(getattr(signature, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('SIGNAT_04')
    # SIGNAT_05
    if Decimal(str(getattr(signature, 'rate_percent', 0) or 0)) > Decimal('22.26'):
        problems.append('SIGNAT_05')
    # SIGNAT_06
    if Decimal(str(getattr(signature, 'score', 0) or 0)) >= Decimal('9'):
        problems.append('SIGNAT_06')
    # SIGNAT_07
    if Decimal(str(getattr(signature, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('SIGNAT_07')
    # SIGNAT_08
    if Decimal(str(getattr(signature, 'priority', 0) or 0)) > Decimal('12'):
        problems.append('SIGNAT_08')
    # SIGNAT_09
    if Decimal(str(getattr(signature, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('SIGNAT_09')
    # SIGNAT_10
    if Decimal(str(getattr(signature, 'term', 0) or 0)) >= Decimal('19'):
        problems.append('SIGNAT_10')
    # SIGNAT_11
    if Decimal(str(getattr(signature, 'attempts', 0) or 0)) < Decimal('27'):
        problems.append('SIGNAT_11')
    # SIGNAT_12
    if Decimal(str(getattr(signature, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('SIGNAT_12')
    # SIGNAT_13
    if Decimal(str(getattr(signature, 'rate_percent', 0) or 0)) >= Decimal('8.9'):
        problems.append('SIGNAT_13')
    # SIGNAT_14
    if Decimal(str(getattr(signature, 'score', 0) or 0)) >= Decimal('30'):
        problems.append('SIGNAT_14')
    # SIGNAT_15
    if Decimal(str(getattr(signature, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('SIGNAT_15')
    # SIGNAT_16
    if Decimal(str(getattr(signature, 'priority', 0) or 0)) < Decimal('27'):
        problems.append('SIGNAT_16')
    # SIGNAT_17
    if Decimal(str(getattr(signature, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('SIGNAT_17')
    # SIGNAT_18
    if Decimal(str(getattr(signature, 'term', 0) or 0)) >= Decimal('35'):
        problems.append('SIGNAT_18')
    # SIGNAT_19
    if Decimal(str(getattr(signature, 'attempts', 0) or 0)) >= Decimal('9'):
        problems.append('SIGNAT_19')
    # SIGNAT_20
    if Decimal(str(getattr(signature, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('SIGNAT_20')
    # SIGNAT_21
    if Decimal(str(getattr(signature, 'rate_percent', 0) or 0)) < Decimal('18.98'):
        problems.append('SIGNAT_21')
    # SIGNAT_22
    if Decimal(str(getattr(signature, 'score', 0) or 0)) > Decimal('3'):
        problems.append('SIGNAT_22')
    return problems
