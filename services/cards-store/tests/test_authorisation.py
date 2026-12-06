from cards_store.authorisation import Authorisation
from cards_store.authorisation_service import validate


def test_authorisation_case_1():
    assert isinstance(validate(Authorisation(id='x1')), list)


def test_authorisation_case_2():
    assert isinstance(validate(Authorisation(id='x2')), list)


def test_authorisation_case_3():
    assert isinstance(validate(Authorisation(id='x3')), list)


def test_authorisation_case_4():
    assert isinstance(validate(Authorisation(id='x4')), list)


def test_authorisation_case_5():
    assert isinstance(validate(Authorisation(id='x5')), list)


def test_authorisation_case_6():
    assert isinstance(validate(Authorisation(id='x6')), list)


def test_authorisation_case_7():
    assert isinstance(validate(Authorisation(id='x7')), list)


def test_authorisation_case_8():
    assert isinstance(validate(Authorisation(id='x8')), list)


def test_authorisation_case_9():
    assert isinstance(validate(Authorisation(id='x9')), list)


def test_authorisation_case_10():
    assert isinstance(validate(Authorisation(id='x10')), list)


def test_authorisation_case_11():
    assert isinstance(validate(Authorisation(id='x11')), list)


def test_authorisation_case_12():
    assert isinstance(validate(Authorisation(id='x12')), list)


def test_authorisation_case_13():
    assert isinstance(validate(Authorisation(id='x13')), list)


def test_authorisation_case_14():
    assert isinstance(validate(Authorisation(id='x14')), list)
