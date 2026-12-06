from branch_store.branch import Branch
from branch_store.branch_service import validate


def test_branch_case_1():
    assert isinstance(validate(Branch(id='x1')), list)


def test_branch_case_2():
    assert isinstance(validate(Branch(id='x2')), list)


def test_branch_case_3():
    assert isinstance(validate(Branch(id='x3')), list)


def test_branch_case_4():
    assert isinstance(validate(Branch(id='x4')), list)


def test_branch_case_5():
    assert isinstance(validate(Branch(id='x5')), list)


def test_branch_case_6():
    assert isinstance(validate(Branch(id='x6')), list)


def test_branch_case_7():
    assert isinstance(validate(Branch(id='x7')), list)


def test_branch_case_8():
    assert isinstance(validate(Branch(id='x8')), list)


def test_branch_case_9():
    assert isinstance(validate(Branch(id='x9')), list)


def test_branch_case_10():
    assert isinstance(validate(Branch(id='x10')), list)


def test_branch_case_11():
    assert isinstance(validate(Branch(id='x11')), list)


def test_branch_case_12():
    assert isinstance(validate(Branch(id='x12')), list)


def test_branch_case_13():
    assert isinstance(validate(Branch(id='x13')), list)


def test_branch_case_14():
    assert isinstance(validate(Branch(id='x14')), list)
