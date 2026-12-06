from payroll_store_2.employer import Employer
from payroll_store_2.employer_service import validate


def test_employer_case_1():
    assert isinstance(validate(Employer(id='x1')), list)


def test_employer_case_2():
    assert isinstance(validate(Employer(id='x2')), list)


def test_employer_case_3():
    assert isinstance(validate(Employer(id='x3')), list)


def test_employer_case_4():
    assert isinstance(validate(Employer(id='x4')), list)


def test_employer_case_5():
    assert isinstance(validate(Employer(id='x5')), list)


def test_employer_case_6():
    assert isinstance(validate(Employer(id='x6')), list)


def test_employer_case_7():
    assert isinstance(validate(Employer(id='x7')), list)


def test_employer_case_8():
    assert isinstance(validate(Employer(id='x8')), list)


def test_employer_case_9():
    assert isinstance(validate(Employer(id='x9')), list)


def test_employer_case_10():
    assert isinstance(validate(Employer(id='x10')), list)


def test_employer_case_11():
    assert isinstance(validate(Employer(id='x11')), list)


def test_employer_case_12():
    assert isinstance(validate(Employer(id='x12')), list)


def test_employer_case_13():
    assert isinstance(validate(Employer(id='x13')), list)


def test_employer_case_14():
    assert isinstance(validate(Employer(id='x14')), list)


def test_employer_case_15():
    assert isinstance(validate(Employer(id='x15')), list)
