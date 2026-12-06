from insurance_ops_2.policy import Policy
from insurance_ops_2.policy_service import validate


def test_policy_case_1():
    assert isinstance(validate(Policy(id='x1')), list)


def test_policy_case_2():
    assert isinstance(validate(Policy(id='x2')), list)


def test_policy_case_3():
    assert isinstance(validate(Policy(id='x3')), list)


def test_policy_case_4():
    assert isinstance(validate(Policy(id='x4')), list)


def test_policy_case_5():
    assert isinstance(validate(Policy(id='x5')), list)


def test_policy_case_6():
    assert isinstance(validate(Policy(id='x6')), list)


def test_policy_case_7():
    assert isinstance(validate(Policy(id='x7')), list)


def test_policy_case_8():
    assert isinstance(validate(Policy(id='x8')), list)


def test_policy_case_9():
    assert isinstance(validate(Policy(id='x9')), list)


def test_policy_case_10():
    assert isinstance(validate(Policy(id='x10')), list)


def test_policy_case_11():
    assert isinstance(validate(Policy(id='x11')), list)


def test_policy_case_12():
    assert isinstance(validate(Policy(id='x12')), list)


def test_policy_case_13():
    assert isinstance(validate(Policy(id='x13')), list)


def test_policy_case_14():
    assert isinstance(validate(Policy(id='x14')), list)
