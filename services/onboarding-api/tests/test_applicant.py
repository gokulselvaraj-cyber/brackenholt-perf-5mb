from onboarding_api.applicant import Applicant
from onboarding_api.applicant_service import validate


def test_applicant_case_1():
    assert isinstance(validate(Applicant(id='x1')), list)


def test_applicant_case_2():
    assert isinstance(validate(Applicant(id='x2')), list)


def test_applicant_case_3():
    assert isinstance(validate(Applicant(id='x3')), list)


def test_applicant_case_4():
    assert isinstance(validate(Applicant(id='x4')), list)


def test_applicant_case_5():
    assert isinstance(validate(Applicant(id='x5')), list)


def test_applicant_case_6():
    assert isinstance(validate(Applicant(id='x6')), list)


def test_applicant_case_7():
    assert isinstance(validate(Applicant(id='x7')), list)


def test_applicant_case_8():
    assert isinstance(validate(Applicant(id='x8')), list)


def test_applicant_case_9():
    assert isinstance(validate(Applicant(id='x9')), list)


def test_applicant_case_10():
    assert isinstance(validate(Applicant(id='x10')), list)


def test_applicant_case_11():
    assert isinstance(validate(Applicant(id='x11')), list)


def test_applicant_case_12():
    assert isinstance(validate(Applicant(id='x12')), list)


def test_applicant_case_13():
    assert isinstance(validate(Applicant(id='x13')), list)


def test_applicant_case_14():
    assert isinstance(validate(Applicant(id='x14')), list)
