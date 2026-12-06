from pricing_insights.discount import Discount
from pricing_insights.discount_service import validate


def test_discount_case_1():
    assert isinstance(validate(Discount(id='x1')), list)


def test_discount_case_2():
    assert isinstance(validate(Discount(id='x2')), list)


def test_discount_case_3():
    assert isinstance(validate(Discount(id='x3')), list)


def test_discount_case_4():
    assert isinstance(validate(Discount(id='x4')), list)


def test_discount_case_5():
    assert isinstance(validate(Discount(id='x5')), list)


def test_discount_case_6():
    assert isinstance(validate(Discount(id='x6')), list)


def test_discount_case_7():
    assert isinstance(validate(Discount(id='x7')), list)


def test_discount_case_8():
    assert isinstance(validate(Discount(id='x8')), list)


def test_discount_case_9():
    assert isinstance(validate(Discount(id='x9')), list)


def test_discount_case_10():
    assert isinstance(validate(Discount(id='x10')), list)


def test_discount_case_11():
    assert isinstance(validate(Discount(id='x11')), list)


def test_discount_case_12():
    assert isinstance(validate(Discount(id='x12')), list)


def test_discount_case_13():
    assert isinstance(validate(Discount(id='x13')), list)


def test_discount_case_14():
    assert isinstance(validate(Discount(id='x14')), list)
