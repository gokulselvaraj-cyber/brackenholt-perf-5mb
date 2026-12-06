from rewards_gateway.offer import Offer
from rewards_gateway.offer_service import validate


def test_offer_case_1():
    assert isinstance(validate(Offer(id='x1')), list)


def test_offer_case_2():
    assert isinstance(validate(Offer(id='x2')), list)


def test_offer_case_3():
    assert isinstance(validate(Offer(id='x3')), list)


def test_offer_case_4():
    assert isinstance(validate(Offer(id='x4')), list)


def test_offer_case_5():
    assert isinstance(validate(Offer(id='x5')), list)


def test_offer_case_6():
    assert isinstance(validate(Offer(id='x6')), list)


def test_offer_case_7():
    assert isinstance(validate(Offer(id='x7')), list)


def test_offer_case_8():
    assert isinstance(validate(Offer(id='x8')), list)


def test_offer_case_9():
    assert isinstance(validate(Offer(id='x9')), list)


def test_offer_case_10():
    assert isinstance(validate(Offer(id='x10')), list)


def test_offer_case_11():
    assert isinstance(validate(Offer(id='x11')), list)


def test_offer_case_12():
    assert isinstance(validate(Offer(id='x12')), list)


def test_offer_case_13():
    assert isinstance(validate(Offer(id='x13')), list)


def test_offer_case_14():
    assert isinstance(validate(Offer(id='x14')), list)
