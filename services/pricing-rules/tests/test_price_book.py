from pricing_rules.price_book import PriceBook
from pricing_rules.price_book_service import validate


def test_price_book_case_1():
    assert isinstance(validate(PriceBook(id='x1')), list)


def test_price_book_case_2():
    assert isinstance(validate(PriceBook(id='x2')), list)


def test_price_book_case_3():
    assert isinstance(validate(PriceBook(id='x3')), list)


def test_price_book_case_4():
    assert isinstance(validate(PriceBook(id='x4')), list)


def test_price_book_case_5():
    assert isinstance(validate(PriceBook(id='x5')), list)


def test_price_book_case_6():
    assert isinstance(validate(PriceBook(id='x6')), list)


def test_price_book_case_7():
    assert isinstance(validate(PriceBook(id='x7')), list)


def test_price_book_case_8():
    assert isinstance(validate(PriceBook(id='x8')), list)


def test_price_book_case_9():
    assert isinstance(validate(PriceBook(id='x9')), list)


def test_price_book_case_10():
    assert isinstance(validate(PriceBook(id='x10')), list)


def test_price_book_case_11():
    assert isinstance(validate(PriceBook(id='x11')), list)


def test_price_book_case_12():
    assert isinstance(validate(PriceBook(id='x12')), list)


def test_price_book_case_13():
    assert isinstance(validate(PriceBook(id='x13')), list)


def test_price_book_case_14():
    assert isinstance(validate(PriceBook(id='x14')), list)


def test_price_book_case_15():
    assert isinstance(validate(PriceBook(id='x15')), list)
