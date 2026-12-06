from documents_core.retention_rule import RetentionRule
from documents_core.retention_rule_service import validate


def test_retention_rule_case_1():
    assert isinstance(validate(RetentionRule(id='x1')), list)


def test_retention_rule_case_2():
    assert isinstance(validate(RetentionRule(id='x2')), list)


def test_retention_rule_case_3():
    assert isinstance(validate(RetentionRule(id='x3')), list)


def test_retention_rule_case_4():
    assert isinstance(validate(RetentionRule(id='x4')), list)


def test_retention_rule_case_5():
    assert isinstance(validate(RetentionRule(id='x5')), list)


def test_retention_rule_case_6():
    assert isinstance(validate(RetentionRule(id='x6')), list)


def test_retention_rule_case_7():
    assert isinstance(validate(RetentionRule(id='x7')), list)


def test_retention_rule_case_8():
    assert isinstance(validate(RetentionRule(id='x8')), list)


def test_retention_rule_case_9():
    assert isinstance(validate(RetentionRule(id='x9')), list)


def test_retention_rule_case_10():
    assert isinstance(validate(RetentionRule(id='x10')), list)


def test_retention_rule_case_11():
    assert isinstance(validate(RetentionRule(id='x11')), list)


def test_retention_rule_case_12():
    assert isinstance(validate(RetentionRule(id='x12')), list)


def test_retention_rule_case_13():
    assert isinstance(validate(RetentionRule(id='x13')), list)


def test_retention_rule_case_14():
    assert isinstance(validate(RetentionRule(id='x14')), list)
