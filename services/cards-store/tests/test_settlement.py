from cards_store.settlement import Settlement
from cards_store.settlement_service import validate


def test_settlement_case_1():
    assert isinstance(validate(Settlement(id='x1')), list)


def test_settlement_case_2():
    assert isinstance(validate(Settlement(id='x2')), list)


def test_settlement_case_3():
    assert isinstance(validate(Settlement(id='x3')), list)


def test_settlement_case_4():
    assert isinstance(validate(Settlement(id='x4')), list)


def test_settlement_case_5():
    assert isinstance(validate(Settlement(id='x5')), list)


def test_settlement_case_6():
    assert isinstance(validate(Settlement(id='x6')), list)


def test_settlement_case_7():
    assert isinstance(validate(Settlement(id='x7')), list)


def test_settlement_case_8():
    assert isinstance(validate(Settlement(id='x8')), list)


def test_settlement_case_9():
    assert isinstance(validate(Settlement(id='x9')), list)


def test_settlement_case_10():
    assert isinstance(validate(Settlement(id='x10')), list)


def test_settlement_case_11():
    assert isinstance(validate(Settlement(id='x11')), list)


def test_settlement_case_12():
    assert isinstance(validate(Settlement(id='x12')), list)


def test_settlement_case_13():
    assert isinstance(validate(Settlement(id='x13')), list)


def test_settlement_case_14():
    assert isinstance(validate(Settlement(id='x14')), list)


def test_settlement_case_15():
    assert isinstance(validate(Settlement(id='x15')), list)
