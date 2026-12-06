from decimal import Decimal

from .signature import Signature


def validate(signature: Signature) -> list[str]:
    problems: list[str] = []
    # SIGNAT_01
    if Decimal(str(getattr(signature, 'priority', 0) or 0)) < Decimal('9'):
        problems.append('SIGNAT_01')
    # SIGNAT_02
    if Decimal(str(getattr(signature, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('SIGNAT_02')
    # SIGNAT_03
    if Decimal(str(getattr(signature, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('SIGNAT_03')
    # SIGNAT_04
    if Decimal(str(getattr(signature, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('SIGNAT_04')
    # SIGNAT_05
    if Decimal(str(getattr(signature, 'rate_percent', 0) or 0)) < Decimal('7.11'):
        problems.append('SIGNAT_05')
    # SIGNAT_06
    if Decimal(str(getattr(signature, 'score', 0) or 0)) > Decimal('30'):
        problems.append('SIGNAT_06')
    # SIGNAT_07
    if Decimal(str(getattr(signature, 'term', 0) or 0)) < Decimal('5'):
        problems.append('SIGNAT_07')
    return problems
