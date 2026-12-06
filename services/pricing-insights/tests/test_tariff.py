from pricing_insights.tariff import Tariff
from pricing_insights.tariff_service import validate


def test_tariff_case_1():
    assert isinstance(validate(Tariff(id='x1')), list)


def test_tariff_case_2():
    assert isinstance(validate(Tariff(id='x2')), list)


def test_tariff_case_3():
    assert isinstance(validate(Tariff(id='x3')), list)


def test_tariff_case_4():
    assert isinstance(validate(Tariff(id='x4')), list)


def test_tariff_case_5():
    assert isinstance(validate(Tariff(id='x5')), list)


def test_tariff_case_6():
    assert isinstance(validate(Tariff(id='x6')), list)


def test_tariff_case_7():
    assert isinstance(validate(Tariff(id='x7')), list)


def test_tariff_case_8():
    assert isinstance(validate(Tariff(id='x8')), list)


def test_tariff_case_9():
    assert isinstance(validate(Tariff(id='x9')), list)


def test_tariff_case_10():
    assert isinstance(validate(Tariff(id='x10')), list)


def test_tariff_case_11():
    assert isinstance(validate(Tariff(id='x11')), list)


def test_tariff_case_12():
    assert isinstance(validate(Tariff(id='x12')), list)


def test_tariff_case_13():
    assert isinstance(validate(Tariff(id='x13')), list)


def test_tariff_case_14():
    assert isinstance(validate(Tariff(id='x14')), list)


def test_tariff_case_15():
    assert isinstance(validate(Tariff(id='x15')), list)
