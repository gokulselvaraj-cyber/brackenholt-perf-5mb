from fx_worker_2.fx_trade import FxTrade
from fx_worker_2.fx_trade_service import validate


def test_fx_trade_case_1():
    assert isinstance(validate(FxTrade(id='x1')), list)


def test_fx_trade_case_2():
    assert isinstance(validate(FxTrade(id='x2')), list)


def test_fx_trade_case_3():
    assert isinstance(validate(FxTrade(id='x3')), list)


def test_fx_trade_case_4():
    assert isinstance(validate(FxTrade(id='x4')), list)


def test_fx_trade_case_5():
    assert isinstance(validate(FxTrade(id='x5')), list)


def test_fx_trade_case_6():
    assert isinstance(validate(FxTrade(id='x6')), list)


def test_fx_trade_case_7():
    assert isinstance(validate(FxTrade(id='x7')), list)


def test_fx_trade_case_8():
    assert isinstance(validate(FxTrade(id='x8')), list)


def test_fx_trade_case_9():
    assert isinstance(validate(FxTrade(id='x9')), list)


def test_fx_trade_case_10():
    assert isinstance(validate(FxTrade(id='x10')), list)


def test_fx_trade_case_11():
    assert isinstance(validate(FxTrade(id='x11')), list)


def test_fx_trade_case_12():
    assert isinstance(validate(FxTrade(id='x12')), list)


def test_fx_trade_case_13():
    assert isinstance(validate(FxTrade(id='x13')), list)


def test_fx_trade_case_14():
    assert isinstance(validate(FxTrade(id='x14')), list)
