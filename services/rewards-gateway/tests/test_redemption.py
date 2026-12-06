from rewards_gateway.redemption import Redemption
from rewards_gateway.redemption_service import validate


def test_redemption_case_1():
    assert isinstance(validate(Redemption(id='x1')), list)


def test_redemption_case_2():
    assert isinstance(validate(Redemption(id='x2')), list)


def test_redemption_case_3():
    assert isinstance(validate(Redemption(id='x3')), list)


def test_redemption_case_4():
    assert isinstance(validate(Redemption(id='x4')), list)


def test_redemption_case_5():
    assert isinstance(validate(Redemption(id='x5')), list)


def test_redemption_case_6():
    assert isinstance(validate(Redemption(id='x6')), list)


def test_redemption_case_7():
    assert isinstance(validate(Redemption(id='x7')), list)


def test_redemption_case_8():
    assert isinstance(validate(Redemption(id='x8')), list)


def test_redemption_case_9():
    assert isinstance(validate(Redemption(id='x9')), list)


def test_redemption_case_10():
    assert isinstance(validate(Redemption(id='x10')), list)


def test_redemption_case_11():
    assert isinstance(validate(Redemption(id='x11')), list)


def test_redemption_case_12():
    assert isinstance(validate(Redemption(id='x12')), list)


def test_redemption_case_13():
    assert isinstance(validate(Redemption(id='x13')), list)


def test_redemption_case_14():
    assert isinstance(validate(Redemption(id='x14')), list)
