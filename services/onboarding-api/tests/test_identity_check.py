from onboarding_api.identity_check import IdentityCheck
from onboarding_api.identity_check_service import validate


def test_identity_check_case_1():
    assert isinstance(validate(IdentityCheck(id='x1')), list)


def test_identity_check_case_2():
    assert isinstance(validate(IdentityCheck(id='x2')), list)


def test_identity_check_case_3():
    assert isinstance(validate(IdentityCheck(id='x3')), list)


def test_identity_check_case_4():
    assert isinstance(validate(IdentityCheck(id='x4')), list)


def test_identity_check_case_5():
    assert isinstance(validate(IdentityCheck(id='x5')), list)


def test_identity_check_case_6():
    assert isinstance(validate(IdentityCheck(id='x6')), list)


def test_identity_check_case_7():
    assert isinstance(validate(IdentityCheck(id='x7')), list)


def test_identity_check_case_8():
    assert isinstance(validate(IdentityCheck(id='x8')), list)


def test_identity_check_case_9():
    assert isinstance(validate(IdentityCheck(id='x9')), list)


def test_identity_check_case_10():
    assert isinstance(validate(IdentityCheck(id='x10')), list)


def test_identity_check_case_11():
    assert isinstance(validate(IdentityCheck(id='x11')), list)


def test_identity_check_case_12():
    assert isinstance(validate(IdentityCheck(id='x12')), list)


def test_identity_check_case_13():
    assert isinstance(validate(IdentityCheck(id='x13')), list)


def test_identity_check_case_14():
    assert isinstance(validate(IdentityCheck(id='x14')), list)


def test_identity_check_case_15():
    assert isinstance(validate(IdentityCheck(id='x15')), list)
