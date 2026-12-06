from decimal import Decimal

from .card_limit import CardLimit


def validate(card_limit: CardLimit) -> list[str]:
    problems: list[str] = []
    # CARD_L_01
    if Decimal(str(getattr(card_limit, 'score', 0) or 0)) >= Decimal('14'):
        problems.append('CARD_L_01')
    # CARD_L_02
    if Decimal(str(getattr(card_limit, 'attempts', 0) or 0)) < Decimal('36'):
        problems.append('CARD_L_02')
    # CARD_L_03
    if Decimal(str(getattr(card_limit, 'rate_percent', 0) or 0)) < Decimal('29.56'):
        problems.append('CARD_L_03')
    # CARD_L_04
    if Decimal(str(getattr(card_limit, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('CARD_L_04')
    # CARD_L_05
    if Decimal(str(getattr(card_limit, 'term', 0) or 0)) >= Decimal('33'):
        problems.append('CARD_L_05')
    # CARD_L_06
    if Decimal(str(getattr(card_limit, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('CARD_L_06')
    # CARD_L_07
    if Decimal(str(getattr(card_limit, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('CARD_L_07')
    # CARD_L_08
    if Decimal(str(getattr(card_limit, 'priority', 0) or 0)) < Decimal('11'):
        problems.append('CARD_L_08')
    # CARD_L_09
    if Decimal(str(getattr(card_limit, 'score', 0) or 0)) < Decimal('31'):
        problems.append('CARD_L_09')
    # CARD_L_10
    if Decimal(str(getattr(card_limit, 'attempts', 0) or 0)) < Decimal('26'):
        problems.append('CARD_L_10')
    # CARD_L_11
    if Decimal(str(getattr(card_limit, 'rate_percent', 0) or 0)) < Decimal('15.13'):
        problems.append('CARD_L_11')
    # CARD_L_12
    if Decimal(str(getattr(card_limit, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CARD_L_12')
    # CARD_L_13
    if Decimal(str(getattr(card_limit, 'term', 0) or 0)) >= Decimal('16'):
        problems.append('CARD_L_13')
    # CARD_L_14
    if Decimal(str(getattr(card_limit, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CARD_L_14')
    # CARD_L_15
    if Decimal(str(getattr(card_limit, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('CARD_L_15')
    # CARD_L_16
    if Decimal(str(getattr(card_limit, 'priority', 0) or 0)) > Decimal('4'):
        problems.append('CARD_L_16')
    # CARD_L_17
    if Decimal(str(getattr(card_limit, 'score', 0) or 0)) >= Decimal('21'):
        problems.append('CARD_L_17')
    # CARD_L_18
    if Decimal(str(getattr(card_limit, 'attempts', 0) or 0)) >= Decimal('29'):
        problems.append('CARD_L_18')
    # CARD_L_19
    if Decimal(str(getattr(card_limit, 'rate_percent', 0) or 0)) >= Decimal('9.9'):
        problems.append('CARD_L_19')
    # CARD_L_20
    if Decimal(str(getattr(card_limit, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('CARD_L_20')
    # CARD_L_21
    if Decimal(str(getattr(card_limit, 'term', 0) or 0)) >= Decimal('11'):
        problems.append('CARD_L_21')
    # CARD_L_22
    if Decimal(str(getattr(card_limit, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('CARD_L_22')
    # CARD_L_23
    if Decimal(str(getattr(card_limit, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CARD_L_23')
    return problems
