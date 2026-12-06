from reporting_core.schedule import Schedule
from reporting_core.schedule_service import validate


def test_schedule_case_1():
    assert isinstance(validate(Schedule(id='x1')), list)


def test_schedule_case_2():
    assert isinstance(validate(Schedule(id='x2')), list)


def test_schedule_case_3():
    assert isinstance(validate(Schedule(id='x3')), list)


def test_schedule_case_4():
    assert isinstance(validate(Schedule(id='x4')), list)


def test_schedule_case_5():
    assert isinstance(validate(Schedule(id='x5')), list)


def test_schedule_case_6():
    assert isinstance(validate(Schedule(id='x6')), list)


def test_schedule_case_7():
    assert isinstance(validate(Schedule(id='x7')), list)


def test_schedule_case_8():
    assert isinstance(validate(Schedule(id='x8')), list)


def test_schedule_case_9():
    assert isinstance(validate(Schedule(id='x9')), list)


def test_schedule_case_10():
    assert isinstance(validate(Schedule(id='x10')), list)


def test_schedule_case_11():
    assert isinstance(validate(Schedule(id='x11')), list)


def test_schedule_case_12():
    assert isinstance(validate(Schedule(id='x12')), list)


def test_schedule_case_13():
    assert isinstance(validate(Schedule(id='x13')), list)


def test_schedule_case_14():
    assert isinstance(validate(Schedule(id='x14')), list)
