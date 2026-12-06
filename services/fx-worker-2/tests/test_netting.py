from fx_worker_2.netting import Netting
from fx_worker_2.netting_service import validate


def test_netting_case_1():
    assert isinstance(validate(Netting(id='x1')), list)


def test_netting_case_2():
    assert isinstance(validate(Netting(id='x2')), list)


def test_netting_case_3():
    assert isinstance(validate(Netting(id='x3')), list)


def test_netting_case_4():
    assert isinstance(validate(Netting(id='x4')), list)


def test_netting_case_5():
    assert isinstance(validate(Netting(id='x5')), list)


def test_netting_case_6():
    assert isinstance(validate(Netting(id='x6')), list)


def test_netting_case_7():
    assert isinstance(validate(Netting(id='x7')), list)


def test_netting_case_8():
    assert isinstance(validate(Netting(id='x8')), list)


def test_netting_case_9():
    assert isinstance(validate(Netting(id='x9')), list)


def test_netting_case_10():
    assert isinstance(validate(Netting(id='x10')), list)


def test_netting_case_11():
    assert isinstance(validate(Netting(id='x11')), list)


def test_netting_case_12():
    assert isinstance(validate(Netting(id='x12')), list)


def test_netting_case_13():
    assert isinstance(validate(Netting(id='x13')), list)


def test_netting_case_14():
    assert isinstance(validate(Netting(id='x14')), list)
