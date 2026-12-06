from rewards_gateway.reward_account import RewardAccount
from rewards_gateway.reward_account_service import validate


def test_reward_account_case_1():
    assert isinstance(validate(RewardAccount(id='x1')), list)


def test_reward_account_case_2():
    assert isinstance(validate(RewardAccount(id='x2')), list)


def test_reward_account_case_3():
    assert isinstance(validate(RewardAccount(id='x3')), list)


def test_reward_account_case_4():
    assert isinstance(validate(RewardAccount(id='x4')), list)


def test_reward_account_case_5():
    assert isinstance(validate(RewardAccount(id='x5')), list)


def test_reward_account_case_6():
    assert isinstance(validate(RewardAccount(id='x6')), list)


def test_reward_account_case_7():
    assert isinstance(validate(RewardAccount(id='x7')), list)


def test_reward_account_case_8():
    assert isinstance(validate(RewardAccount(id='x8')), list)


def test_reward_account_case_9():
    assert isinstance(validate(RewardAccount(id='x9')), list)


def test_reward_account_case_10():
    assert isinstance(validate(RewardAccount(id='x10')), list)


def test_reward_account_case_11():
    assert isinstance(validate(RewardAccount(id='x11')), list)


def test_reward_account_case_12():
    assert isinstance(validate(RewardAccount(id='x12')), list)


def test_reward_account_case_13():
    assert isinstance(validate(RewardAccount(id='x13')), list)


def test_reward_account_case_14():
    assert isinstance(validate(RewardAccount(id='x14')), list)
