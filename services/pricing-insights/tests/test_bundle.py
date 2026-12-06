from pricing_insights.bundle import Bundle
from pricing_insights.bundle_service import validate


def test_bundle_case_1():
    assert isinstance(validate(Bundle(id='x1')), list)


def test_bundle_case_2():
    assert isinstance(validate(Bundle(id='x2')), list)


def test_bundle_case_3():
    assert isinstance(validate(Bundle(id='x3')), list)


def test_bundle_case_4():
    assert isinstance(validate(Bundle(id='x4')), list)


def test_bundle_case_5():
    assert isinstance(validate(Bundle(id='x5')), list)


def test_bundle_case_6():
    assert isinstance(validate(Bundle(id='x6')), list)


def test_bundle_case_7():
    assert isinstance(validate(Bundle(id='x7')), list)


def test_bundle_case_8():
    assert isinstance(validate(Bundle(id='x8')), list)


def test_bundle_case_9():
    assert isinstance(validate(Bundle(id='x9')), list)


def test_bundle_case_10():
    assert isinstance(validate(Bundle(id='x10')), list)


def test_bundle_case_11():
    assert isinstance(validate(Bundle(id='x11')), list)


def test_bundle_case_12():
    assert isinstance(validate(Bundle(id='x12')), list)


def test_bundle_case_13():
    assert isinstance(validate(Bundle(id='x13')), list)


def test_bundle_case_14():
    assert isinstance(validate(Bundle(id='x14')), list)
