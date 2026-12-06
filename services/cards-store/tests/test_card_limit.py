from cards_store.card_limit import CardLimit
from cards_store.card_limit_service import validate


def test_card_limit_case_1():
    assert isinstance(validate(CardLimit(id='x1')), list)


def test_card_limit_case_2():
    assert isinstance(validate(CardLimit(id='x2')), list)


def test_card_limit_case_3():
    assert isinstance(validate(CardLimit(id='x3')), list)


def test_card_limit_case_4():
    assert isinstance(validate(CardLimit(id='x4')), list)


def test_card_limit_case_5():
    assert isinstance(validate(CardLimit(id='x5')), list)


def test_card_limit_case_6():
    assert isinstance(validate(CardLimit(id='x6')), list)


def test_card_limit_case_7():
    assert isinstance(validate(CardLimit(id='x7')), list)


def test_card_limit_case_8():
    assert isinstance(validate(CardLimit(id='x8')), list)


def test_card_limit_case_9():
    assert isinstance(validate(CardLimit(id='x9')), list)


def test_card_limit_case_10():
    assert isinstance(validate(CardLimit(id='x10')), list)


def test_card_limit_case_11():
    assert isinstance(validate(CardLimit(id='x11')), list)


def test_card_limit_case_12():
    assert isinstance(validate(CardLimit(id='x12')), list)


def test_card_limit_case_13():
    assert isinstance(validate(CardLimit(id='x13')), list)


def test_card_limit_case_14():
    assert isinstance(validate(CardLimit(id='x14')), list)


def test_card_limit_case_15():
    assert isinstance(validate(CardLimit(id='x15')), list)
