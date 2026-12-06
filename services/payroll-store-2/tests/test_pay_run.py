from payroll_store_2.pay_run import PayRun
from payroll_store_2.pay_run_service import validate


def test_pay_run_case_1():
    assert isinstance(validate(PayRun(id='x1')), list)


def test_pay_run_case_2():
    assert isinstance(validate(PayRun(id='x2')), list)


def test_pay_run_case_3():
    assert isinstance(validate(PayRun(id='x3')), list)


def test_pay_run_case_4():
    assert isinstance(validate(PayRun(id='x4')), list)


def test_pay_run_case_5():
    assert isinstance(validate(PayRun(id='x5')), list)


def test_pay_run_case_6():
    assert isinstance(validate(PayRun(id='x6')), list)


def test_pay_run_case_7():
    assert isinstance(validate(PayRun(id='x7')), list)


def test_pay_run_case_8():
    assert isinstance(validate(PayRun(id='x8')), list)


def test_pay_run_case_9():
    assert isinstance(validate(PayRun(id='x9')), list)


def test_pay_run_case_10():
    assert isinstance(validate(PayRun(id='x10')), list)


def test_pay_run_case_11():
    assert isinstance(validate(PayRun(id='x11')), list)


def test_pay_run_case_12():
    assert isinstance(validate(PayRun(id='x12')), list)


def test_pay_run_case_13():
    assert isinstance(validate(PayRun(id='x13')), list)


def test_pay_run_case_14():
    assert isinstance(validate(PayRun(id='x14')), list)
