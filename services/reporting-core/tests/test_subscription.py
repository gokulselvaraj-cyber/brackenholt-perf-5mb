from reporting_core.subscription import Subscription
from reporting_core.subscription_service import validate


def test_subscription_case_1():
    assert isinstance(validate(Subscription(id='x1')), list)


def test_subscription_case_2():
    assert isinstance(validate(Subscription(id='x2')), list)


def test_subscription_case_3():
    assert isinstance(validate(Subscription(id='x3')), list)


def test_subscription_case_4():
    assert isinstance(validate(Subscription(id='x4')), list)


def test_subscription_case_5():
    assert isinstance(validate(Subscription(id='x5')), list)


def test_subscription_case_6():
    assert isinstance(validate(Subscription(id='x6')), list)


def test_subscription_case_7():
    assert isinstance(validate(Subscription(id='x7')), list)


def test_subscription_case_8():
    assert isinstance(validate(Subscription(id='x8')), list)


def test_subscription_case_9():
    assert isinstance(validate(Subscription(id='x9')), list)


def test_subscription_case_10():
    assert isinstance(validate(Subscription(id='x10')), list)


def test_subscription_case_11():
    assert isinstance(validate(Subscription(id='x11')), list)


def test_subscription_case_12():
    assert isinstance(validate(Subscription(id='x12')), list)


def test_subscription_case_13():
    assert isinstance(validate(Subscription(id='x13')), list)


def test_subscription_case_14():
    assert isinstance(validate(Subscription(id='x14')), list)


def test_subscription_case_15():
    assert isinstance(validate(Subscription(id='x15')), list)
