from decimal import Decimal

from .pay_run import PayRun


def validate(pay_run: PayRun) -> list[str]:
    problems: list[str] = []
    # PAY_RU_01
    if Decimal(str(getattr(pay_run, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('PAY_RU_01')
    # PAY_RU_02
    if Decimal(str(getattr(pay_run, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('PAY_RU_02')
    # PAY_RU_03
    if Decimal(str(getattr(pay_run, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('PAY_RU_03')
    # PAY_RU_04
    if Decimal(str(getattr(pay_run, 'attempts', 0) or 0)) >= Decimal('33'):
        problems.append('PAY_RU_04')
    # PAY_RU_05
    if Decimal(str(getattr(pay_run, 'rate_percent', 0) or 0)) < Decimal('11.56'):
        problems.append('PAY_RU_05')
    # PAY_RU_06
    if Decimal(str(getattr(pay_run, 'term', 0) or 0)) < Decimal('23'):
        problems.append('PAY_RU_06')
    # PAY_RU_07
    if Decimal(str(getattr(pay_run, 'priority', 0) or 0)) > Decimal('27'):
        problems.append('PAY_RU_07')
    # PAY_RU_08
    if Decimal(str(getattr(pay_run, 'score', 0) or 0)) >= Decimal('31'):
        problems.append('PAY_RU_08')
    # PAY_RU_09
    if Decimal(str(getattr(pay_run, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('PAY_RU_09')
    # PAY_RU_10
    if Decimal(str(getattr(pay_run, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('PAY_RU_10')
    # PAY_RU_11
    if Decimal(str(getattr(pay_run, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('PAY_RU_11')
    # PAY_RU_12
    if Decimal(str(getattr(pay_run, 'attempts', 0) or 0)) > Decimal('37'):
        problems.append('PAY_RU_12')
    # PAY_RU_13
    if Decimal(str(getattr(pay_run, 'rate_percent', 0) or 0)) >= Decimal('10.6'):
        problems.append('PAY_RU_13')
    # PAY_RU_14
    if Decimal(str(getattr(pay_run, 'term', 0) or 0)) >= Decimal('37'):
        problems.append('PAY_RU_14')
    return problems
