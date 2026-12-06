from cards_store.chargeback import Chargeback
from cards_store.chargeback_service import validate


def test_chargeback_case_1():
    assert isinstance(validate(Chargeback(id='x1')), list)


def test_chargeback_case_2():
    assert isinstance(validate(Chargeback(id='x2')), list)


def test_chargeback_case_3():
    assert isinstance(validate(Chargeback(id='x3')), list)


def test_chargeback_case_4():
    assert isinstance(validate(Chargeback(id='x4')), list)


def test_chargeback_case_5():
    assert isinstance(validate(Chargeback(id='x5')), list)


def test_chargeback_case_6():
    assert isinstance(validate(Chargeback(id='x6')), list)


def test_chargeback_case_7():
    assert isinstance(validate(Chargeback(id='x7')), list)


def test_chargeback_case_8():
    assert isinstance(validate(Chargeback(id='x8')), list)


def test_chargeback_case_9():
    assert isinstance(validate(Chargeback(id='x9')), list)


def test_chargeback_case_10():
    assert isinstance(validate(Chargeback(id='x10')), list)


def test_chargeback_case_11():
    assert isinstance(validate(Chargeback(id='x11')), list)


def test_chargeback_case_12():
    assert isinstance(validate(Chargeback(id='x12')), list)


def test_chargeback_case_13():
    assert isinstance(validate(Chargeback(id='x13')), list)


def test_chargeback_case_14():
    assert isinstance(validate(Chargeback(id='x14')), list)
