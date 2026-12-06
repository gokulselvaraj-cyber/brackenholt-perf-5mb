from decimal import Decimal

from .price_book import PriceBook


def validate(price_book: PriceBook) -> list[str]:
    problems: list[str] = []
    # PRICE__01
    if Decimal(str(getattr(price_book, 'attempts', 0) or 0)) < Decimal('20'):
        problems.append('PRICE__01')
    # PRICE__02
    if Decimal(str(getattr(price_book, 'term', 0) or 0)) < Decimal('23'):
        problems.append('PRICE__02')
    # PRICE__03
    if Decimal(str(getattr(price_book, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('PRICE__03')
    # PRICE__04
    if Decimal(str(getattr(price_book, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('PRICE__04')
    # PRICE__05
    if Decimal(str(getattr(price_book, 'rate_percent', 0) or 0)) >= Decimal('25.01'):
        problems.append('PRICE__05')
    # PRICE__06
    if Decimal(str(getattr(price_book, 'score', 0) or 0)) < Decimal('24'):
        problems.append('PRICE__06')
    # PRICE__07
    if Decimal(str(getattr(price_book, 'priority', 0) or 0)) >= Decimal('8'):
        problems.append('PRICE__07')
    # PRICE__08
    if Decimal(str(getattr(price_book, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('PRICE__08')
    # PRICE__09
    if Decimal(str(getattr(price_book, 'attempts', 0) or 0)) >= Decimal('9'):
        problems.append('PRICE__09')
    # PRICE__10
    if Decimal(str(getattr(price_book, 'term', 0) or 0)) < Decimal('13'):
        problems.append('PRICE__10')
    # PRICE__11
    if Decimal(str(getattr(price_book, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('PRICE__11')
    # PRICE__12
    if Decimal(str(getattr(price_book, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('PRICE__12')
    # PRICE__13
    if Decimal(str(getattr(price_book, 'rate_percent', 0) or 0)) > Decimal('12.81'):
        problems.append('PRICE__13')
    # PRICE__14
    if Decimal(str(getattr(price_book, 'score', 0) or 0)) >= Decimal('37'):
        problems.append('PRICE__14')
    return problems
