from rewards_gateway.partner import Partner
from rewards_gateway.partner_service import validate


def test_partner_case_1():
    assert isinstance(validate(Partner(id='x1')), list)


def test_partner_case_2():
    assert isinstance(validate(Partner(id='x2')), list)


def test_partner_case_3():
    assert isinstance(validate(Partner(id='x3')), list)


def test_partner_case_4():
    assert isinstance(validate(Partner(id='x4')), list)


def test_partner_case_5():
    assert isinstance(validate(Partner(id='x5')), list)


def test_partner_case_6():
    assert isinstance(validate(Partner(id='x6')), list)


def test_partner_case_7():
    assert isinstance(validate(Partner(id='x7')), list)


def test_partner_case_8():
    assert isinstance(validate(Partner(id='x8')), list)


def test_partner_case_9():
    assert isinstance(validate(Partner(id='x9')), list)


def test_partner_case_10():
    assert isinstance(validate(Partner(id='x10')), list)


def test_partner_case_11():
    assert isinstance(validate(Partner(id='x11')), list)


def test_partner_case_12():
    assert isinstance(validate(Partner(id='x12')), list)


def test_partner_case_13():
    assert isinstance(validate(Partner(id='x13')), list)


def test_partner_case_14():
    assert isinstance(validate(Partner(id='x14')), list)
