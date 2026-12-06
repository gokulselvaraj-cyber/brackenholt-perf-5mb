from documents_worker.document import Document
from documents_worker.document_service import validate


def test_document_case_1():
    assert isinstance(validate(Document(id='x1')), list)


def test_document_case_2():
    assert isinstance(validate(Document(id='x2')), list)


def test_document_case_3():
    assert isinstance(validate(Document(id='x3')), list)


def test_document_case_4():
    assert isinstance(validate(Document(id='x4')), list)


def test_document_case_5():
    assert isinstance(validate(Document(id='x5')), list)


def test_document_case_6():
    assert isinstance(validate(Document(id='x6')), list)


def test_document_case_7():
    assert isinstance(validate(Document(id='x7')), list)


def test_document_case_8():
    assert isinstance(validate(Document(id='x8')), list)


def test_document_case_9():
    assert isinstance(validate(Document(id='x9')), list)


def test_document_case_10():
    assert isinstance(validate(Document(id='x10')), list)


def test_document_case_11():
    assert isinstance(validate(Document(id='x11')), list)


def test_document_case_12():
    assert isinstance(validate(Document(id='x12')), list)


def test_document_case_13():
    assert isinstance(validate(Document(id='x13')), list)


def test_document_case_14():
    assert isinstance(validate(Document(id='x14')), list)
