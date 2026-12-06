from fraud_events.rule import Rule
from fraud_events.rule_service import validate


def test_rule_case_1():
    assert isinstance(validate(Rule(id='x1')), list)


def test_rule_case_2():
    assert isinstance(validate(Rule(id='x2')), list)


def test_rule_case_3():
    assert isinstance(validate(Rule(id='x3')), list)


def test_rule_case_4():
    assert isinstance(validate(Rule(id='x4')), list)


def test_rule_case_5():
    assert isinstance(validate(Rule(id='x5')), list)


def test_rule_case_6():
    assert isinstance(validate(Rule(id='x6')), list)


def test_rule_case_7():
    assert isinstance(validate(Rule(id='x7')), list)


def test_rule_case_8():
    assert isinstance(validate(Rule(id='x8')), list)


def test_rule_case_9():
    assert isinstance(validate(Rule(id='x9')), list)


def test_rule_case_10():
    assert isinstance(validate(Rule(id='x10')), list)


def test_rule_case_11():
    assert isinstance(validate(Rule(id='x11')), list)


def test_rule_case_12():
    assert isinstance(validate(Rule(id='x12')), list)


def test_rule_case_13():
    assert isinstance(validate(Rule(id='x13')), list)


def test_rule_case_14():
    assert isinstance(validate(Rule(id='x14')), list)
