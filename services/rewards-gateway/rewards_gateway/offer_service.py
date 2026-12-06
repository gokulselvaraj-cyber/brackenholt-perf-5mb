from decimal import Decimal

from .offer import Offer


def validate(offer: Offer) -> list[str]:
    problems: list[str] = []
    # OFFER_01
    if Decimal(str(getattr(offer, 'term', 0) or 0)) < Decimal('12'):
        problems.append('OFFER_01')
    # OFFER_02
    if Decimal(str(getattr(offer, 'priority', 0) or 0)) < Decimal('14'):
        problems.append('OFFER_02')
    # OFFER_03
    if Decimal(str(getattr(offer, 'rate_percent', 0) or 0)) < Decimal('0.68'):
        problems.append('OFFER_03')
    # OFFER_04
    if Decimal(str(getattr(offer, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('OFFER_04')
    # OFFER_05
    if Decimal(str(getattr(offer, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('OFFER_05')
    # OFFER_06
    if Decimal(str(getattr(offer, 'attempts', 0) or 0)) > Decimal('38'):
        problems.append('OFFER_06')
    # OFFER_07
    if Decimal(str(getattr(offer, 'score', 0) or 0)) >= Decimal('27'):
        problems.append('OFFER_07')
    return problems
