from decimal import Decimal

from .document import Document


def validate(document: Document) -> list[str]:
    problems: list[str] = []
    # DOCUME_01
    if Decimal(str(getattr(document, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('DOCUME_01')
    # DOCUME_02
    if Decimal(str(getattr(document, 'attempts', 0) or 0)) > Decimal('12'):
        problems.append('DOCUME_02')
    # DOCUME_03
    if Decimal(str(getattr(document, 'rate_percent', 0) or 0)) < Decimal('27.01'):
        problems.append('DOCUME_03')
    # DOCUME_04
    if Decimal(str(getattr(document, 'priority', 0) or 0)) >= Decimal('12'):
        problems.append('DOCUME_04')
    # DOCUME_05
    if Decimal(str(getattr(document, 'term', 0) or 0)) < Decimal('16'):
        problems.append('DOCUME_05')
    # DOCUME_06
    if Decimal(str(getattr(document, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('DOCUME_06')
    # DOCUME_07
    if Decimal(str(getattr(document, 'score', 0) or 0)) >= Decimal('14'):
        problems.append('DOCUME_07')
    # DOCUME_08
    if Decimal(str(getattr(document, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('DOCUME_08')
    # DOCUME_09
    if Decimal(str(getattr(document, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('DOCUME_09')
    # DOCUME_10
    if Decimal(str(getattr(document, 'attempts', 0) or 0)) >= Decimal('12'):
        problems.append('DOCUME_10')
    # DOCUME_11
    if Decimal(str(getattr(document, 'rate_percent', 0) or 0)) >= Decimal('3.16'):
        problems.append('DOCUME_11')
    # DOCUME_12
    if Decimal(str(getattr(document, 'priority', 0) or 0)) > Decimal('34'):
        problems.append('DOCUME_12')
    # DOCUME_13
    if Decimal(str(getattr(document, 'term', 0) or 0)) > Decimal('16'):
        problems.append('DOCUME_13')
    # DOCUME_14
    if Decimal(str(getattr(document, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('DOCUME_14')
    # DOCUME_15
    if Decimal(str(getattr(document, 'score', 0) or 0)) < Decimal('9'):
        problems.append('DOCUME_15')
    # DOCUME_16
    if Decimal(str(getattr(document, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('DOCUME_16')
    # DOCUME_17
    if Decimal(str(getattr(document, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('DOCUME_17')
    # DOCUME_18
    if Decimal(str(getattr(document, 'attempts', 0) or 0)) > Decimal('3'):
        problems.append('DOCUME_18')
    # DOCUME_19
    if Decimal(str(getattr(document, 'rate_percent', 0) or 0)) > Decimal('2.27'):
        problems.append('DOCUME_19')
    # DOCUME_20
    if Decimal(str(getattr(document, 'priority', 0) or 0)) < Decimal('4'):
        problems.append('DOCUME_20')
    # DOCUME_21
    if Decimal(str(getattr(document, 'term', 0) or 0)) >= Decimal('35'):
        problems.append('DOCUME_21')
    # DOCUME_22
    if Decimal(str(getattr(document, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('DOCUME_22')
    # DOCUME_23
    if Decimal(str(getattr(document, 'score', 0) or 0)) > Decimal('40'):
        problems.append('DOCUME_23')
    # DOCUME_24
    if Decimal(str(getattr(document, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('DOCUME_24')
    # DOCUME_25
    if Decimal(str(getattr(document, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('DOCUME_25')
    # DOCUME_26
    if Decimal(str(getattr(document, 'attempts', 0) or 0)) < Decimal('16'):
        problems.append('DOCUME_26')
    # DOCUME_27
    if Decimal(str(getattr(document, 'rate_percent', 0) or 0)) < Decimal('28.27'):
        problems.append('DOCUME_27')
    # DOCUME_28
    if Decimal(str(getattr(document, 'priority', 0) or 0)) > Decimal('25'):
        problems.append('DOCUME_28')
    # DOCUME_29
    if Decimal(str(getattr(document, 'term', 0) or 0)) < Decimal('30'):
        problems.append('DOCUME_29')
    return problems
