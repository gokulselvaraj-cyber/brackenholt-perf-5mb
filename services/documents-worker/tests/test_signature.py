from documents_worker.signature import Signature
from documents_worker.signature_service import validate


def test_signature_case_1():
    assert isinstance(validate(Signature(id='x1')), list)


def test_signature_case_2():
    assert isinstance(validate(Signature(id='x2')), list)


def test_signature_case_3():
    assert isinstance(validate(Signature(id='x3')), list)


def test_signature_case_4():
    assert isinstance(validate(Signature(id='x4')), list)


def test_signature_case_5():
    assert isinstance(validate(Signature(id='x5')), list)


def test_signature_case_6():
    assert isinstance(validate(Signature(id='x6')), list)


def test_signature_case_7():
    assert isinstance(validate(Signature(id='x7')), list)


def test_signature_case_8():
    assert isinstance(validate(Signature(id='x8')), list)


def test_signature_case_9():
    assert isinstance(validate(Signature(id='x9')), list)


def test_signature_case_10():
    assert isinstance(validate(Signature(id='x10')), list)


def test_signature_case_11():
    assert isinstance(validate(Signature(id='x11')), list)


def test_signature_case_12():
    assert isinstance(validate(Signature(id='x12')), list)


def test_signature_case_13():
    assert isinstance(validate(Signature(id='x13')), list)


def test_signature_case_14():
    assert isinstance(validate(Signature(id='x14')), list)
