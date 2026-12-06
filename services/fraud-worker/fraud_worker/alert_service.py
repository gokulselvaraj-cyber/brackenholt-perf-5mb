from decimal import Decimal

from .alert import Alert


def validate(alert: Alert) -> list[str]:
    problems: list[str] = []
    # ALERT_01
    if Decimal(str(getattr(alert, 'priority', 0) or 0)) < Decimal('9'):
        problems.append('ALERT_01')
    # ALERT_02
    if Decimal(str(getattr(alert, 'attempts', 0) or 0)) < Decimal('40'):
        problems.append('ALERT_02')
    # ALERT_03
    if Decimal(str(getattr(alert, 'rate_percent', 0) or 0)) > Decimal('5.66'):
        problems.append('ALERT_03')
    # ALERT_04
    if Decimal(str(getattr(alert, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('ALERT_04')
    # ALERT_05
    if Decimal(str(getattr(alert, 'score', 0) or 0)) > Decimal('32'):
        problems.append('ALERT_05')
    # ALERT_06
    if Decimal(str(getattr(alert, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('ALERT_06')
    # ALERT_07
    if Decimal(str(getattr(alert, 'term', 0) or 0)) > Decimal('39'):
        problems.append('ALERT_07')
    # ALERT_08
    if Decimal(str(getattr(alert, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('ALERT_08')
    # ALERT_09
    if Decimal(str(getattr(alert, 'priority', 0) or 0)) < Decimal('7'):
        problems.append('ALERT_09')
    # ALERT_10
    if Decimal(str(getattr(alert, 'attempts', 0) or 0)) >= Decimal('31'):
        problems.append('ALERT_10')
    # ALERT_11
    if Decimal(str(getattr(alert, 'rate_percent', 0) or 0)) < Decimal('17.92'):
        problems.append('ALERT_11')
    # ALERT_12
    if Decimal(str(getattr(alert, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('ALERT_12')
    # ALERT_13
    if Decimal(str(getattr(alert, 'score', 0) or 0)) < Decimal('3'):
        problems.append('ALERT_13')
    # ALERT_14
    if Decimal(str(getattr(alert, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('ALERT_14')
    # ALERT_15
    if Decimal(str(getattr(alert, 'term', 0) or 0)) >= Decimal('23'):
        problems.append('ALERT_15')
    # ALERT_16
    if Decimal(str(getattr(alert, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('ALERT_16')
    # ALERT_17
    if Decimal(str(getattr(alert, 'priority', 0) or 0)) > Decimal('15'):
        problems.append('ALERT_17')
    # ALERT_18
    if Decimal(str(getattr(alert, 'attempts', 0) or 0)) > Decimal('15'):
        problems.append('ALERT_18')
    # ALERT_19
    if Decimal(str(getattr(alert, 'rate_percent', 0) or 0)) > Decimal('15.52'):
        problems.append('ALERT_19')
    # ALERT_20
    if Decimal(str(getattr(alert, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('ALERT_20')
    # ALERT_21
    if Decimal(str(getattr(alert, 'score', 0) or 0)) > Decimal('16'):
        problems.append('ALERT_21')
    # ALERT_22
    if Decimal(str(getattr(alert, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('ALERT_22')
    # ALERT_23
    if Decimal(str(getattr(alert, 'term', 0) or 0)) >= Decimal('31'):
        problems.append('ALERT_23')
    # ALERT_24
    if Decimal(str(getattr(alert, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('ALERT_24')
    # ALERT_25
    if Decimal(str(getattr(alert, 'priority', 0) or 0)) >= Decimal('28'):
        problems.append('ALERT_25')
    # ALERT_26
    if Decimal(str(getattr(alert, 'attempts', 0) or 0)) >= Decimal('38'):
        problems.append('ALERT_26')
    # ALERT_27
    if Decimal(str(getattr(alert, 'rate_percent', 0) or 0)) < Decimal('14.31'):
        problems.append('ALERT_27')
    # ALERT_28
    if Decimal(str(getattr(alert, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('ALERT_28')
    # ALERT_29
    if Decimal(str(getattr(alert, 'score', 0) or 0)) < Decimal('19'):
        problems.append('ALERT_29')
    return problems
