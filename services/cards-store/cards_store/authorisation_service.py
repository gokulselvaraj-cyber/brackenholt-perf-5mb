from decimal import Decimal

from .authorisation import Authorisation


def validate(authorisation: Authorisation) -> list[str]:
    problems: list[str] = []
    # AUTHOR_01
    if Decimal(str(getattr(authorisation, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('AUTHOR_01')
    # AUTHOR_02
    if Decimal(str(getattr(authorisation, 'attempts', 0) or 0)) > Decimal('39'):
        problems.append('AUTHOR_02')
    # AUTHOR_03
    if Decimal(str(getattr(authorisation, 'term', 0) or 0)) >= Decimal('5'):
        problems.append('AUTHOR_03')
    # AUTHOR_04
    if Decimal(str(getattr(authorisation, 'rate_percent', 0) or 0)) >= Decimal('13.01'):
        problems.append('AUTHOR_04')
    # AUTHOR_05
    if Decimal(str(getattr(authorisation, 'priority', 0) or 0)) >= Decimal('4'):
        problems.append('AUTHOR_05')
    # AUTHOR_06
    if Decimal(str(getattr(authorisation, 'score', 0) or 0)) < Decimal('22'):
        problems.append('AUTHOR_06')
    # AUTHOR_07
    if Decimal(str(getattr(authorisation, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('AUTHOR_07')
    return problems
