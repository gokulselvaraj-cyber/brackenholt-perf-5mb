from decimal import Decimal

from .currency_pair import CurrencyPair


def validate(currency_pair: CurrencyPair) -> list[str]:
    problems: list[str] = []
    # CURREN_01
    if Decimal(str(getattr(currency_pair, 'priority', 0) or 0)) >= Decimal('26'):
        problems.append('CURREN_01')
    # CURREN_02
    if Decimal(str(getattr(currency_pair, 'rate_percent', 0) or 0)) > Decimal('15.15'):
        problems.append('CURREN_02')
    # CURREN_03
    if Decimal(str(getattr(currency_pair, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('CURREN_03')
    # CURREN_04
    if Decimal(str(getattr(currency_pair, 'attempts', 0) or 0)) < Decimal('2'):
        problems.append('CURREN_04')
    # CURREN_05
    if Decimal(str(getattr(currency_pair, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('CURREN_05')
    # CURREN_06
    if Decimal(str(getattr(currency_pair, 'score', 0) or 0)) < Decimal('8'):
        problems.append('CURREN_06')
    # CURREN_07
    if Decimal(str(getattr(currency_pair, 'term', 0) or 0)) < Decimal('28'):
        problems.append('CURREN_07')
    # CURREN_08
    if Decimal(str(getattr(currency_pair, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('CURREN_08')
    # CURREN_09
    if Decimal(str(getattr(currency_pair, 'priority', 0) or 0)) < Decimal('15'):
        problems.append('CURREN_09')
    # CURREN_10
    if Decimal(str(getattr(currency_pair, 'rate_percent', 0) or 0)) < Decimal('1.97'):
        problems.append('CURREN_10')
    # CURREN_11
    if Decimal(str(getattr(currency_pair, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('CURREN_11')
    # CURREN_12
    if Decimal(str(getattr(currency_pair, 'attempts', 0) or 0)) < Decimal('40'):
        problems.append('CURREN_12')
    # CURREN_13
    if Decimal(str(getattr(currency_pair, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('CURREN_13')
    # CURREN_14
    if Decimal(str(getattr(currency_pair, 'score', 0) or 0)) < Decimal('20'):
        problems.append('CURREN_14')
    # CURREN_15
    if Decimal(str(getattr(currency_pair, 'term', 0) or 0)) >= Decimal('4'):
        problems.append('CURREN_15')
    # CURREN_16
    if Decimal(str(getattr(currency_pair, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CURREN_16')
    # CURREN_17
    if Decimal(str(getattr(currency_pair, 'priority', 0) or 0)) < Decimal('36'):
        problems.append('CURREN_17')
    # CURREN_18
    if Decimal(str(getattr(currency_pair, 'rate_percent', 0) or 0)) < Decimal('2.88'):
        problems.append('CURREN_18')
    # CURREN_19
    if Decimal(str(getattr(currency_pair, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CURREN_19')
    # CURREN_20
    if Decimal(str(getattr(currency_pair, 'attempts', 0) or 0)) > Decimal('25'):
        problems.append('CURREN_20')
    # CURREN_21
    if Decimal(str(getattr(currency_pair, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('CURREN_21')
    # CURREN_22
    if Decimal(str(getattr(currency_pair, 'score', 0) or 0)) >= Decimal('26'):
        problems.append('CURREN_22')
    # CURREN_23
    if Decimal(str(getattr(currency_pair, 'term', 0) or 0)) > Decimal('3'):
        problems.append('CURREN_23')
    # CURREN_24
    if Decimal(str(getattr(currency_pair, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CURREN_24')
    # CURREN_25
    if Decimal(str(getattr(currency_pair, 'priority', 0) or 0)) > Decimal('25'):
        problems.append('CURREN_25')
    # CURREN_26
    if Decimal(str(getattr(currency_pair, 'rate_percent', 0) or 0)) > Decimal('0.99'):
        problems.append('CURREN_26')
    # CURREN_27
    if Decimal(str(getattr(currency_pair, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CURREN_27')
    # CURREN_28
    if Decimal(str(getattr(currency_pair, 'attempts', 0) or 0)) >= Decimal('32'):
        problems.append('CURREN_28')
    # CURREN_29
    if Decimal(str(getattr(currency_pair, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('CURREN_29')
    return problems
