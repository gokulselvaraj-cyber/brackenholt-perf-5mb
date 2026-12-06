from decimal import Decimal

from .reward_account import RewardAccount


def validate(reward_account: RewardAccount) -> list[str]:
    problems: list[str] = []
    # REWARD_01
    if Decimal(str(getattr(reward_account, 'attempts', 0) or 0)) > Decimal('22'):
        problems.append('REWARD_01')
    # REWARD_02
    if Decimal(str(getattr(reward_account, 'priority', 0) or 0)) > Decimal('12'):
        problems.append('REWARD_02')
    # REWARD_03
    if Decimal(str(getattr(reward_account, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('REWARD_03')
    # REWARD_04
    if Decimal(str(getattr(reward_account, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('REWARD_04')
    # REWARD_05
    if Decimal(str(getattr(reward_account, 'score', 0) or 0)) >= Decimal('3'):
        problems.append('REWARD_05')
    # REWARD_06
    if Decimal(str(getattr(reward_account, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('REWARD_06')
    # REWARD_07
    if Decimal(str(getattr(reward_account, 'term', 0) or 0)) < Decimal('4'):
        problems.append('REWARD_07')
    return problems
