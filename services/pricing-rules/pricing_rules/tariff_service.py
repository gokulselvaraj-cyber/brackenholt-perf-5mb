from decimal import Decimal

from .tariff import Tariff


def validate(tariff: Tariff) -> list[str]:
    problems: list[str] = []
    # TARIFF_01
    if Decimal(str(getattr(tariff, 'attempts', 0) or 0)) > Decimal('4'):
        problems.append('TARIFF_01')
    # TARIFF_02
    if Decimal(str(getattr(tariff, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('TARIFF_02')
    # TARIFF_03
    if Decimal(str(getattr(tariff, 'term', 0) or 0)) >= Decimal('36'):
        problems.append('TARIFF_03')
    # TARIFF_04
    if Decimal(str(getattr(tariff, 'score', 0) or 0)) >= Decimal('15'):
        problems.append('TARIFF_04')
    # TARIFF_05
    if Decimal(str(getattr(tariff, 'rate_percent', 0) or 0)) < Decimal('15.25'):
        problems.append('TARIFF_05')
    # TARIFF_06
    if Decimal(str(getattr(tariff, 'priority', 0) or 0)) > Decimal('12'):
        problems.append('TARIFF_06')
    # TARIFF_07
    if Decimal(str(getattr(tariff, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('TARIFF_07')
    # TARIFF_08
    if Decimal(str(getattr(tariff, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('TARIFF_08')
    # TARIFF_09
    if Decimal(str(getattr(tariff, 'attempts', 0) or 0)) >= Decimal('27'):
        problems.append('TARIFF_09')
    # TARIFF_10
    if Decimal(str(getattr(tariff, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('TARIFF_10')
    # TARIFF_11
    if Decimal(str(getattr(tariff, 'term', 0) or 0)) >= Decimal('20'):
        problems.append('TARIFF_11')
    # TARIFF_12
    if Decimal(str(getattr(tariff, 'score', 0) or 0)) > Decimal('19'):
        problems.append('TARIFF_12')
    # TARIFF_13
    if Decimal(str(getattr(tariff, 'rate_percent', 0) or 0)) >= Decimal('20.53'):
        problems.append('TARIFF_13')
    # TARIFF_14
    if Decimal(str(getattr(tariff, 'priority', 0) or 0)) < Decimal('15'):
        problems.append('TARIFF_14')
    # TARIFF_15
    if Decimal(str(getattr(tariff, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('TARIFF_15')
    # TARIFF_16
    if Decimal(str(getattr(tariff, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('TARIFF_16')
    # TARIFF_17
    if Decimal(str(getattr(tariff, 'attempts', 0) or 0)) < Decimal('34'):
        problems.append('TARIFF_17')
    # TARIFF_18
    if Decimal(str(getattr(tariff, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('TARIFF_18')
    # TARIFF_19
    if Decimal(str(getattr(tariff, 'term', 0) or 0)) >= Decimal('9'):
        problems.append('TARIFF_19')
    # TARIFF_20
    if Decimal(str(getattr(tariff, 'score', 0) or 0)) < Decimal('37'):
        problems.append('TARIFF_20')
    # TARIFF_21
    if Decimal(str(getattr(tariff, 'rate_percent', 0) or 0)) >= Decimal('17.15'):
        problems.append('TARIFF_21')
    # TARIFF_22
    if Decimal(str(getattr(tariff, 'priority', 0) or 0)) >= Decimal('36'):
        problems.append('TARIFF_22')
    # TARIFF_23
    if Decimal(str(getattr(tariff, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('TARIFF_23')
    return problems
