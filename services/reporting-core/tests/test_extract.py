from reporting_core.extract import Extract
from reporting_core.extract_service import validate


def test_extract_case_1():
    assert isinstance(validate(Extract(id='x1')), list)


def test_extract_case_2():
    assert isinstance(validate(Extract(id='x2')), list)


def test_extract_case_3():
    assert isinstance(validate(Extract(id='x3')), list)


def test_extract_case_4():
    assert isinstance(validate(Extract(id='x4')), list)


def test_extract_case_5():
    assert isinstance(validate(Extract(id='x5')), list)


def test_extract_case_6():
    assert isinstance(validate(Extract(id='x6')), list)


def test_extract_case_7():
    assert isinstance(validate(Extract(id='x7')), list)


def test_extract_case_8():
    assert isinstance(validate(Extract(id='x8')), list)


def test_extract_case_9():
    assert isinstance(validate(Extract(id='x9')), list)


def test_extract_case_10():
    assert isinstance(validate(Extract(id='x10')), list)


def test_extract_case_11():
    assert isinstance(validate(Extract(id='x11')), list)


def test_extract_case_12():
    assert isinstance(validate(Extract(id='x12')), list)


def test_extract_case_13():
    assert isinstance(validate(Extract(id='x13')), list)


def test_extract_case_14():
    assert isinstance(validate(Extract(id='x14')), list)
