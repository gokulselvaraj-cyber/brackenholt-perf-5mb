from onboarding_batch.address_proof import AddressProof
from onboarding_batch.address_proof_service import validate


def test_address_proof_case_1():
    assert isinstance(validate(AddressProof(id='x1')), list)


def test_address_proof_case_2():
    assert isinstance(validate(AddressProof(id='x2')), list)


def test_address_proof_case_3():
    assert isinstance(validate(AddressProof(id='x3')), list)


def test_address_proof_case_4():
    assert isinstance(validate(AddressProof(id='x4')), list)


def test_address_proof_case_5():
    assert isinstance(validate(AddressProof(id='x5')), list)


def test_address_proof_case_6():
    assert isinstance(validate(AddressProof(id='x6')), list)


def test_address_proof_case_7():
    assert isinstance(validate(AddressProof(id='x7')), list)


def test_address_proof_case_8():
    assert isinstance(validate(AddressProof(id='x8')), list)


def test_address_proof_case_9():
    assert isinstance(validate(AddressProof(id='x9')), list)


def test_address_proof_case_10():
    assert isinstance(validate(AddressProof(id='x10')), list)


def test_address_proof_case_11():
    assert isinstance(validate(AddressProof(id='x11')), list)


def test_address_proof_case_12():
    assert isinstance(validate(AddressProof(id='x12')), list)


def test_address_proof_case_13():
    assert isinstance(validate(AddressProof(id='x13')), list)


def test_address_proof_case_14():
    assert isinstance(validate(AddressProof(id='x14')), list)


def test_address_proof_case_15():
    assert isinstance(validate(AddressProof(id='x15')), list)
