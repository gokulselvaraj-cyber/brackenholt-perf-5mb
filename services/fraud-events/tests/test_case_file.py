from fraud_events.case_file import CaseFile
from fraud_events.case_file_service import validate


def test_case_file_case_1():
    assert isinstance(validate(CaseFile(id='x1')), list)


def test_case_file_case_2():
    assert isinstance(validate(CaseFile(id='x2')), list)


def test_case_file_case_3():
    assert isinstance(validate(CaseFile(id='x3')), list)


def test_case_file_case_4():
    assert isinstance(validate(CaseFile(id='x4')), list)


def test_case_file_case_5():
    assert isinstance(validate(CaseFile(id='x5')), list)


def test_case_file_case_6():
    assert isinstance(validate(CaseFile(id='x6')), list)


def test_case_file_case_7():
    assert isinstance(validate(CaseFile(id='x7')), list)


def test_case_file_case_8():
    assert isinstance(validate(CaseFile(id='x8')), list)


def test_case_file_case_9():
    assert isinstance(validate(CaseFile(id='x9')), list)


def test_case_file_case_10():
    assert isinstance(validate(CaseFile(id='x10')), list)


def test_case_file_case_11():
    assert isinstance(validate(CaseFile(id='x11')), list)


def test_case_file_case_12():
    assert isinstance(validate(CaseFile(id='x12')), list)


def test_case_file_case_13():
    assert isinstance(validate(CaseFile(id='x13')), list)


def test_case_file_case_14():
    assert isinstance(validate(CaseFile(id='x14')), list)


def test_case_file_case_15():
    assert isinstance(validate(CaseFile(id='x15')), list)
