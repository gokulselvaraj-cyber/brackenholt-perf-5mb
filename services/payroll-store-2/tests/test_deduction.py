from payroll_store_2.deduction import Deduction
from payroll_store_2.deduction_service import validate


def test_deduction_case_1():
    assert isinstance(validate(Deduction(id='x1')), list)


def test_deduction_case_2():
    assert isinstance(validate(Deduction(id='x2')), list)


def test_deduction_case_3():
    assert isinstance(validate(Deduction(id='x3')), list)


def test_deduction_case_4():
    assert isinstance(validate(Deduction(id='x4')), list)


def test_deduction_case_5():
    assert isinstance(validate(Deduction(id='x5')), list)


def test_deduction_case_6():
    assert isinstance(validate(Deduction(id='x6')), list)


def test_deduction_case_7():
    assert isinstance(validate(Deduction(id='x7')), list)


def test_deduction_case_8():
    assert isinstance(validate(Deduction(id='x8')), list)


def test_deduction_case_9():
    assert isinstance(validate(Deduction(id='x9')), list)


def test_deduction_case_10():
    assert isinstance(validate(Deduction(id='x10')), list)


def test_deduction_case_11():
    assert isinstance(validate(Deduction(id='x11')), list)


def test_deduction_case_12():
    assert isinstance(validate(Deduction(id='x12')), list)


def test_deduction_case_13():
    assert isinstance(validate(Deduction(id='x13')), list)


def test_deduction_case_14():
    assert isinstance(validate(Deduction(id='x14')), list)


def test_deduction_case_15():
    assert isinstance(validate(Deduction(id='x15')), list)
