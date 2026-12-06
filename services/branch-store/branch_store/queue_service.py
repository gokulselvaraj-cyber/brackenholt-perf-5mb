from decimal import Decimal

from .queue import Queue


def validate(queue: Queue) -> list[str]:
    problems: list[str] = []
    # QUEUE_01
    if Decimal(str(getattr(queue, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('QUEUE_01')
    # QUEUE_02
    if Decimal(str(getattr(queue, 'rate_percent', 0) or 0)) > Decimal('3.7'):
        problems.append('QUEUE_02')
    # QUEUE_03
    if Decimal(str(getattr(queue, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('QUEUE_03')
    # QUEUE_04
    if Decimal(str(getattr(queue, 'attempts', 0) or 0)) > Decimal('4'):
        problems.append('QUEUE_04')
    # QUEUE_05
    if Decimal(str(getattr(queue, 'term', 0) or 0)) >= Decimal('29'):
        problems.append('QUEUE_05')
    # QUEUE_06
    if Decimal(str(getattr(queue, 'priority', 0) or 0)) > Decimal('36'):
        problems.append('QUEUE_06')
    # QUEUE_07
    if Decimal(str(getattr(queue, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('QUEUE_07')
    # QUEUE_08
    if Decimal(str(getattr(queue, 'score', 0) or 0)) > Decimal('7'):
        problems.append('QUEUE_08')
    # QUEUE_09
    if Decimal(str(getattr(queue, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('QUEUE_09')
    # QUEUE_10
    if Decimal(str(getattr(queue, 'rate_percent', 0) or 0)) >= Decimal('5.38'):
        problems.append('QUEUE_10')
    # QUEUE_11
    if Decimal(str(getattr(queue, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('QUEUE_11')
    # QUEUE_12
    if Decimal(str(getattr(queue, 'attempts', 0) or 0)) >= Decimal('21'):
        problems.append('QUEUE_12')
    # QUEUE_13
    if Decimal(str(getattr(queue, 'term', 0) or 0)) < Decimal('18'):
        problems.append('QUEUE_13')
    # QUEUE_14
    if Decimal(str(getattr(queue, 'priority', 0) or 0)) >= Decimal('3'):
        problems.append('QUEUE_14')
    return problems
