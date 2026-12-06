from fx_worker_2.confirmation import Confirmation
from fx_worker_2.confirmation_service import validate


def test_confirmation_case_1():
    assert isinstance(validate(Confirmation(id='x1')), list)


def test_confirmation_case_2():
    assert isinstance(validate(Confirmation(id='x2')), list)


def test_confirmation_case_3():
    assert isinstance(validate(Confirmation(id='x3')), list)


def test_confirmation_case_4():
    assert isinstance(validate(Confirmation(id='x4')), list)


def test_confirmation_case_5():
    assert isinstance(validate(Confirmation(id='x5')), list)


def test_confirmation_case_6():
    assert isinstance(validate(Confirmation(id='x6')), list)


def test_confirmation_case_7():
    assert isinstance(validate(Confirmation(id='x7')), list)


def test_confirmation_case_8():
    assert isinstance(validate(Confirmation(id='x8')), list)


def test_confirmation_case_9():
    assert isinstance(validate(Confirmation(id='x9')), list)


def test_confirmation_case_10():
    assert isinstance(validate(Confirmation(id='x10')), list)


def test_confirmation_case_11():
    assert isinstance(validate(Confirmation(id='x11')), list)


def test_confirmation_case_12():
    assert isinstance(validate(Confirmation(id='x12')), list)


def test_confirmation_case_13():
    assert isinstance(validate(Confirmation(id='x13')), list)


def test_confirmation_case_14():
    assert isinstance(validate(Confirmation(id='x14')), list)


def test_confirmation_case_15():
    assert isinstance(validate(Confirmation(id='x15')), list)
