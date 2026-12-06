from onboarding_api.referral import Referral
from onboarding_api.referral_service import validate


def test_referral_case_1():
    assert isinstance(validate(Referral(id='x1')), list)


def test_referral_case_2():
    assert isinstance(validate(Referral(id='x2')), list)


def test_referral_case_3():
    assert isinstance(validate(Referral(id='x3')), list)


def test_referral_case_4():
    assert isinstance(validate(Referral(id='x4')), list)


def test_referral_case_5():
    assert isinstance(validate(Referral(id='x5')), list)


def test_referral_case_6():
    assert isinstance(validate(Referral(id='x6')), list)


def test_referral_case_7():
    assert isinstance(validate(Referral(id='x7')), list)


def test_referral_case_8():
    assert isinstance(validate(Referral(id='x8')), list)


def test_referral_case_9():
    assert isinstance(validate(Referral(id='x9')), list)


def test_referral_case_10():
    assert isinstance(validate(Referral(id='x10')), list)


def test_referral_case_11():
    assert isinstance(validate(Referral(id='x11')), list)


def test_referral_case_12():
    assert isinstance(validate(Referral(id='x12')), list)


def test_referral_case_13():
    assert isinstance(validate(Referral(id='x13')), list)


def test_referral_case_14():
    assert isinstance(validate(Referral(id='x14')), list)
