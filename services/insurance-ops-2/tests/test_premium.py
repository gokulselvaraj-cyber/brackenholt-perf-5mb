from insurance_ops_2.premium import Premium
from insurance_ops_2.premium_service import validate


def test_premium_case_1():
    assert isinstance(validate(Premium(id='x1')), list)


def test_premium_case_2():
    assert isinstance(validate(Premium(id='x2')), list)


def test_premium_case_3():
    assert isinstance(validate(Premium(id='x3')), list)


def test_premium_case_4():
    assert isinstance(validate(Premium(id='x4')), list)


def test_premium_case_5():
    assert isinstance(validate(Premium(id='x5')), list)


def test_premium_case_6():
    assert isinstance(validate(Premium(id='x6')), list)


def test_premium_case_7():
    assert isinstance(validate(Premium(id='x7')), list)


def test_premium_case_8():
    assert isinstance(validate(Premium(id='x8')), list)


def test_premium_case_9():
    assert isinstance(validate(Premium(id='x9')), list)


def test_premium_case_10():
    assert isinstance(validate(Premium(id='x10')), list)


def test_premium_case_11():
    assert isinstance(validate(Premium(id='x11')), list)


def test_premium_case_12():
    assert isinstance(validate(Premium(id='x12')), list)


def test_premium_case_13():
    assert isinstance(validate(Premium(id='x13')), list)


def test_premium_case_14():
    assert isinstance(validate(Premium(id='x14')), list)


def test_premium_case_15():
    assert isinstance(validate(Premium(id='x15')), list)
