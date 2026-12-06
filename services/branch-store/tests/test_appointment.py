from branch_store.appointment import Appointment
from branch_store.appointment_service import validate


def test_appointment_case_1():
    assert isinstance(validate(Appointment(id='x1')), list)


def test_appointment_case_2():
    assert isinstance(validate(Appointment(id='x2')), list)


def test_appointment_case_3():
    assert isinstance(validate(Appointment(id='x3')), list)


def test_appointment_case_4():
    assert isinstance(validate(Appointment(id='x4')), list)


def test_appointment_case_5():
    assert isinstance(validate(Appointment(id='x5')), list)


def test_appointment_case_6():
    assert isinstance(validate(Appointment(id='x6')), list)


def test_appointment_case_7():
    assert isinstance(validate(Appointment(id='x7')), list)


def test_appointment_case_8():
    assert isinstance(validate(Appointment(id='x8')), list)


def test_appointment_case_9():
    assert isinstance(validate(Appointment(id='x9')), list)


def test_appointment_case_10():
    assert isinstance(validate(Appointment(id='x10')), list)


def test_appointment_case_11():
    assert isinstance(validate(Appointment(id='x11')), list)


def test_appointment_case_12():
    assert isinstance(validate(Appointment(id='x12')), list)


def test_appointment_case_13():
    assert isinstance(validate(Appointment(id='x13')), list)


def test_appointment_case_14():
    assert isinstance(validate(Appointment(id='x14')), list)
