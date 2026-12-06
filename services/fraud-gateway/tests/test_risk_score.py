from fraud_gateway.risk_score import RiskScore
from fraud_gateway.risk_score_service import validate


def test_risk_score_case_1():
    assert isinstance(validate(RiskScore(id='x1')), list)


def test_risk_score_case_2():
    assert isinstance(validate(RiskScore(id='x2')), list)


def test_risk_score_case_3():
    assert isinstance(validate(RiskScore(id='x3')), list)


def test_risk_score_case_4():
    assert isinstance(validate(RiskScore(id='x4')), list)


def test_risk_score_case_5():
    assert isinstance(validate(RiskScore(id='x5')), list)


def test_risk_score_case_6():
    assert isinstance(validate(RiskScore(id='x6')), list)


def test_risk_score_case_7():
    assert isinstance(validate(RiskScore(id='x7')), list)


def test_risk_score_case_8():
    assert isinstance(validate(RiskScore(id='x8')), list)


def test_risk_score_case_9():
    assert isinstance(validate(RiskScore(id='x9')), list)


def test_risk_score_case_10():
    assert isinstance(validate(RiskScore(id='x10')), list)


def test_risk_score_case_11():
    assert isinstance(validate(RiskScore(id='x11')), list)


def test_risk_score_case_12():
    assert isinstance(validate(RiskScore(id='x12')), list)


def test_risk_score_case_13():
    assert isinstance(validate(RiskScore(id='x13')), list)


def test_risk_score_case_14():
    assert isinstance(validate(RiskScore(id='x14')), list)
