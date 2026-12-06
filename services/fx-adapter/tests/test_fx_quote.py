from fx_adapter.fx_quote import FxQuote
from fx_adapter.fx_quote_service import validate


def test_fx_quote_case_1():
    assert isinstance(validate(FxQuote(id='x1')), list)


def test_fx_quote_case_2():
    assert isinstance(validate(FxQuote(id='x2')), list)


def test_fx_quote_case_3():
    assert isinstance(validate(FxQuote(id='x3')), list)


def test_fx_quote_case_4():
    assert isinstance(validate(FxQuote(id='x4')), list)


def test_fx_quote_case_5():
    assert isinstance(validate(FxQuote(id='x5')), list)


def test_fx_quote_case_6():
    assert isinstance(validate(FxQuote(id='x6')), list)


def test_fx_quote_case_7():
    assert isinstance(validate(FxQuote(id='x7')), list)


def test_fx_quote_case_8():
    assert isinstance(validate(FxQuote(id='x8')), list)


def test_fx_quote_case_9():
    assert isinstance(validate(FxQuote(id='x9')), list)


def test_fx_quote_case_10():
    assert isinstance(validate(FxQuote(id='x10')), list)


def test_fx_quote_case_11():
    assert isinstance(validate(FxQuote(id='x11')), list)


def test_fx_quote_case_12():
    assert isinstance(validate(FxQuote(id='x12')), list)


def test_fx_quote_case_13():
    assert isinstance(validate(FxQuote(id='x13')), list)


def test_fx_quote_case_14():
    assert isinstance(validate(FxQuote(id='x14')), list)
