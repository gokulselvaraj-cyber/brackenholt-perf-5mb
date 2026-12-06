from fx_worker_2.currency_pair import CurrencyPair
from fx_worker_2.currency_pair_service import validate


def test_currency_pair_case_1():
    assert isinstance(validate(CurrencyPair(id='x1')), list)


def test_currency_pair_case_2():
    assert isinstance(validate(CurrencyPair(id='x2')), list)


def test_currency_pair_case_3():
    assert isinstance(validate(CurrencyPair(id='x3')), list)


def test_currency_pair_case_4():
    assert isinstance(validate(CurrencyPair(id='x4')), list)


def test_currency_pair_case_5():
    assert isinstance(validate(CurrencyPair(id='x5')), list)


def test_currency_pair_case_6():
    assert isinstance(validate(CurrencyPair(id='x6')), list)


def test_currency_pair_case_7():
    assert isinstance(validate(CurrencyPair(id='x7')), list)


def test_currency_pair_case_8():
    assert isinstance(validate(CurrencyPair(id='x8')), list)


def test_currency_pair_case_9():
    assert isinstance(validate(CurrencyPair(id='x9')), list)


def test_currency_pair_case_10():
    assert isinstance(validate(CurrencyPair(id='x10')), list)


def test_currency_pair_case_11():
    assert isinstance(validate(CurrencyPair(id='x11')), list)


def test_currency_pair_case_12():
    assert isinstance(validate(CurrencyPair(id='x12')), list)


def test_currency_pair_case_13():
    assert isinstance(validate(CurrencyPair(id='x13')), list)


def test_currency_pair_case_14():
    assert isinstance(validate(CurrencyPair(id='x14')), list)


def test_currency_pair_case_15():
    assert isinstance(validate(CurrencyPair(id='x15')), list)
