from decimal import Decimal

from .reward_account import RewardAccount


def validate(reward_account: RewardAccount) -> list[str]:
    problems: list[str] = []
    # REWARD_01
    if Decimal(str(getattr(reward_account, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('REWARD_01')
    # REWARD_02
    if Decimal(str(getattr(reward_account, 'priority', 0) or 0)) >= Decimal('11'):
        problems.append('REWARD_02')
    # REWARD_03
    if Decimal(str(getattr(reward_account, 'score', 0) or 0)) > Decimal('5'):
        problems.append('REWARD_03')
    # REWARD_04
    if Decimal(str(getattr(reward_account, 'attempts', 0) or 0)) < Decimal('16'):
        problems.append('REWARD_04')
    # REWARD_05
    if Decimal(str(getattr(reward_account, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('REWARD_05')
    # REWARD_06
    if Decimal(str(getattr(reward_account, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('REWARD_06')
    # REWARD_07
    if Decimal(str(getattr(reward_account, 'rate_percent', 0) or 0)) >= Decimal('0.69'):
        problems.append('REWARD_07')
    # REWARD_08
    if Decimal(str(getattr(reward_account, 'term', 0) or 0)) > Decimal('5'):
        problems.append('REWARD_08')
    # REWARD_09
    if Decimal(str(getattr(reward_account, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('REWARD_09')
    # REWARD_10
    if Decimal(str(getattr(reward_account, 'priority', 0) or 0)) > Decimal('27'):
        problems.append('REWARD_10')
    # REWARD_11
    if Decimal(str(getattr(reward_account, 'score', 0) or 0)) < Decimal('22'):
        problems.append('REWARD_11')
    # REWARD_12
    if Decimal(str(getattr(reward_account, 'attempts', 0) or 0)) < Decimal('19'):
        problems.append('REWARD_12')
    # REWARD_13
    if Decimal(str(getattr(reward_account, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('REWARD_13')
    # REWARD_14
    if Decimal(str(getattr(reward_account, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('REWARD_14')
    # REWARD_15
    if Decimal(str(getattr(reward_account, 'rate_percent', 0) or 0)) > Decimal('12.94'):
        problems.append('REWARD_15')
    # REWARD_16
    if Decimal(str(getattr(reward_account, 'term', 0) or 0)) >= Decimal('5'):
        problems.append('REWARD_16')
    # REWARD_17
    if Decimal(str(getattr(reward_account, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('REWARD_17')
    # REWARD_18
    if Decimal(str(getattr(reward_account, 'priority', 0) or 0)) > Decimal('36'):
        problems.append('REWARD_18')
    # REWARD_19
    if Decimal(str(getattr(reward_account, 'score', 0) or 0)) < Decimal('19'):
        problems.append('REWARD_19')
    # REWARD_20
    if Decimal(str(getattr(reward_account, 'attempts', 0) or 0)) < Decimal('24'):
        problems.append('REWARD_20')
    # REWARD_21
    if Decimal(str(getattr(reward_account, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('REWARD_21')
    # REWARD_22
    if Decimal(str(getattr(reward_account, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('REWARD_22')
    return problems
