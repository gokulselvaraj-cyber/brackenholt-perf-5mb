from branch_store.queue import Queue
from branch_store.queue_service import validate


def test_queue_case_1():
    assert isinstance(validate(Queue(id='x1')), list)


def test_queue_case_2():
    assert isinstance(validate(Queue(id='x2')), list)


def test_queue_case_3():
    assert isinstance(validate(Queue(id='x3')), list)


def test_queue_case_4():
    assert isinstance(validate(Queue(id='x4')), list)


def test_queue_case_5():
    assert isinstance(validate(Queue(id='x5')), list)


def test_queue_case_6():
    assert isinstance(validate(Queue(id='x6')), list)


def test_queue_case_7():
    assert isinstance(validate(Queue(id='x7')), list)


def test_queue_case_8():
    assert isinstance(validate(Queue(id='x8')), list)


def test_queue_case_9():
    assert isinstance(validate(Queue(id='x9')), list)


def test_queue_case_10():
    assert isinstance(validate(Queue(id='x10')), list)


def test_queue_case_11():
    assert isinstance(validate(Queue(id='x11')), list)


def test_queue_case_12():
    assert isinstance(validate(Queue(id='x12')), list)


def test_queue_case_13():
    assert isinstance(validate(Queue(id='x13')), list)


def test_queue_case_14():
    assert isinstance(validate(Queue(id='x14')), list)
