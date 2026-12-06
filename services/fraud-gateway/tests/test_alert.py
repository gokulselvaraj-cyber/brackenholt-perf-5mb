from fraud_gateway.alert import Alert
from fraud_gateway.alert_service import validate


def test_alert_case_1():
    assert isinstance(validate(Alert(id='x1')), list)


def test_alert_case_2():
    assert isinstance(validate(Alert(id='x2')), list)


def test_alert_case_3():
    assert isinstance(validate(Alert(id='x3')), list)


def test_alert_case_4():
    assert isinstance(validate(Alert(id='x4')), list)


def test_alert_case_5():
    assert isinstance(validate(Alert(id='x5')), list)


def test_alert_case_6():
    assert isinstance(validate(Alert(id='x6')), list)


def test_alert_case_7():
    assert isinstance(validate(Alert(id='x7')), list)


def test_alert_case_8():
    assert isinstance(validate(Alert(id='x8')), list)


def test_alert_case_9():
    assert isinstance(validate(Alert(id='x9')), list)


def test_alert_case_10():
    assert isinstance(validate(Alert(id='x10')), list)


def test_alert_case_11():
    assert isinstance(validate(Alert(id='x11')), list)


def test_alert_case_12():
    assert isinstance(validate(Alert(id='x12')), list)


def test_alert_case_13():
    assert isinstance(validate(Alert(id='x13')), list)


def test_alert_case_14():
    assert isinstance(validate(Alert(id='x14')), list)


def test_alert_case_15():
    assert isinstance(validate(Alert(id='x15')), list)
