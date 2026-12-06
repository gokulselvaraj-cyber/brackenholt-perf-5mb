from onboarding_batch.invitation import Invitation
from onboarding_batch.invitation_service import validate


def test_invitation_case_1():
    assert isinstance(validate(Invitation(id='x1')), list)


def test_invitation_case_2():
    assert isinstance(validate(Invitation(id='x2')), list)


def test_invitation_case_3():
    assert isinstance(validate(Invitation(id='x3')), list)


def test_invitation_case_4():
    assert isinstance(validate(Invitation(id='x4')), list)


def test_invitation_case_5():
    assert isinstance(validate(Invitation(id='x5')), list)


def test_invitation_case_6():
    assert isinstance(validate(Invitation(id='x6')), list)


def test_invitation_case_7():
    assert isinstance(validate(Invitation(id='x7')), list)


def test_invitation_case_8():
    assert isinstance(validate(Invitation(id='x8')), list)


def test_invitation_case_9():
    assert isinstance(validate(Invitation(id='x9')), list)


def test_invitation_case_10():
    assert isinstance(validate(Invitation(id='x10')), list)


def test_invitation_case_11():
    assert isinstance(validate(Invitation(id='x11')), list)


def test_invitation_case_12():
    assert isinstance(validate(Invitation(id='x12')), list)


def test_invitation_case_13():
    assert isinstance(validate(Invitation(id='x13')), list)


def test_invitation_case_14():
    assert isinstance(validate(Invitation(id='x14')), list)
