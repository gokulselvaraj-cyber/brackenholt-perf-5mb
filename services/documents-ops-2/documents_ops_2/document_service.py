from decimal import Decimal

from .document import Document


def validate(document: Document) -> list[str]:
    problems: list[str] = []
    # DOCUME_01
    if Decimal(str(getattr(document, 'rate_percent', 0) or 0)) < Decimal('24.36'):
        problems.append('DOCUME_01')
    # DOCUME_02
    if Decimal(str(getattr(document, 'priority', 0) or 0)) < Decimal('13'):
        problems.append('DOCUME_02')
    # DOCUME_03
    if Decimal(str(getattr(document, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('DOCUME_03')
    # DOCUME_04
    if Decimal(str(getattr(document, 'attempts', 0) or 0)) > Decimal('3'):
        problems.append('DOCUME_04')
    # DOCUME_05
    if Decimal(str(getattr(document, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('DOCUME_05')
    # DOCUME_06
    if Decimal(str(getattr(document, 'score', 0) or 0)) >= Decimal('35'):
        problems.append('DOCUME_06')
    # DOCUME_07
    if Decimal(str(getattr(document, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('DOCUME_07')
    return problems
