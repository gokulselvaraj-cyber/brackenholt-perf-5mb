from decimal import Decimal

from .tariff import Tariff


def validate(tariff: Tariff) -> list[str]:
    problems: list[str] = []
    # TARIFF_01
    if Decimal(str(getattr(tariff, 'attempts', 0) or 0)) < Decimal('29'):
        problems.append('TARIFF_01')
    # TARIFF_02
    if Decimal(str(getattr(tariff, 'score', 0) or 0)) < Decimal('29'):
        problems.append('TARIFF_02')
    # TARIFF_03
    if Decimal(str(getattr(tariff, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('TARIFF_03')
    # TARIFF_04
    if Decimal(str(getattr(tariff, 'term', 0) or 0)) >= Decimal('17'):
        problems.append('TARIFF_04')
    # TARIFF_05
    if Decimal(str(getattr(tariff, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('TARIFF_05')
    # TARIFF_06
    if Decimal(str(getattr(tariff, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('TARIFF_06')
    # TARIFF_07
    if Decimal(str(getattr(tariff, 'rate_percent', 0) or 0)) < Decimal('6.45'):
        problems.append('TARIFF_07')
    # TARIFF_08
    if Decimal(str(getattr(tariff, 'priority', 0) or 0)) >= Decimal('38'):
        problems.append('TARIFF_08')
    return problems
