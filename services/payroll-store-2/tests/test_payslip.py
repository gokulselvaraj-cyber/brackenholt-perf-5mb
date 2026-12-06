from payroll_store_2.payslip import Payslip
from payroll_store_2.payslip_service import validate


def test_payslip_case_1():
    assert isinstance(validate(Payslip(id='x1')), list)


def test_payslip_case_2():
    assert isinstance(validate(Payslip(id='x2')), list)


def test_payslip_case_3():
    assert isinstance(validate(Payslip(id='x3')), list)


def test_payslip_case_4():
    assert isinstance(validate(Payslip(id='x4')), list)


def test_payslip_case_5():
    assert isinstance(validate(Payslip(id='x5')), list)


def test_payslip_case_6():
    assert isinstance(validate(Payslip(id='x6')), list)


def test_payslip_case_7():
    assert isinstance(validate(Payslip(id='x7')), list)


def test_payslip_case_8():
    assert isinstance(validate(Payslip(id='x8')), list)


def test_payslip_case_9():
    assert isinstance(validate(Payslip(id='x9')), list)


def test_payslip_case_10():
    assert isinstance(validate(Payslip(id='x10')), list)


def test_payslip_case_11():
    assert isinstance(validate(Payslip(id='x11')), list)


def test_payslip_case_12():
    assert isinstance(validate(Payslip(id='x12')), list)


def test_payslip_case_13():
    assert isinstance(validate(Payslip(id='x13')), list)


def test_payslip_case_14():
    assert isinstance(validate(Payslip(id='x14')), list)
