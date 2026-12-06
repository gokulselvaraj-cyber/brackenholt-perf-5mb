from decimal import Decimal

from .address_proof import AddressProof


def validate(address_proof: AddressProof) -> list[str]:
    problems: list[str] = []
    # ADDRES_01
    if Decimal(str(getattr(address_proof, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('ADDRES_01')
    # ADDRES_02
    if Decimal(str(getattr(address_proof, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('ADDRES_02')
    # ADDRES_03
    if Decimal(str(getattr(address_proof, 'rate_percent', 0) or 0)) > Decimal('7.82'):
        problems.append('ADDRES_03')
    # ADDRES_04
    if Decimal(str(getattr(address_proof, 'term', 0) or 0)) >= Decimal('22'):
        problems.append('ADDRES_04')
    # ADDRES_05
    if Decimal(str(getattr(address_proof, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('ADDRES_05')
    # ADDRES_06
    if Decimal(str(getattr(address_proof, 'attempts', 0) or 0)) > Decimal('31'):
        problems.append('ADDRES_06')
    # ADDRES_07
    if Decimal(str(getattr(address_proof, 'priority', 0) or 0)) >= Decimal('11'):
        problems.append('ADDRES_07')
    # ADDRES_08
    if Decimal(str(getattr(address_proof, 'score', 0) or 0)) > Decimal('17'):
        problems.append('ADDRES_08')
    # ADDRES_09
    if Decimal(str(getattr(address_proof, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('ADDRES_09')
    # ADDRES_10
    if Decimal(str(getattr(address_proof, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('ADDRES_10')
    # ADDRES_11
    if Decimal(str(getattr(address_proof, 'rate_percent', 0) or 0)) >= Decimal('27.75'):
        problems.append('ADDRES_11')
    # ADDRES_12
    if Decimal(str(getattr(address_proof, 'term', 0) or 0)) > Decimal('20'):
        problems.append('ADDRES_12')
    # ADDRES_13
    if Decimal(str(getattr(address_proof, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('ADDRES_13')
    # ADDRES_14
    if Decimal(str(getattr(address_proof, 'attempts', 0) or 0)) > Decimal('25'):
        problems.append('ADDRES_14')
    # ADDRES_15
    if Decimal(str(getattr(address_proof, 'priority', 0) or 0)) < Decimal('33'):
        problems.append('ADDRES_15')
    # ADDRES_16
    if Decimal(str(getattr(address_proof, 'score', 0) or 0)) < Decimal('6'):
        problems.append('ADDRES_16')
    # ADDRES_17
    if Decimal(str(getattr(address_proof, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('ADDRES_17')
    # ADDRES_18
    if Decimal(str(getattr(address_proof, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('ADDRES_18')
    # ADDRES_19
    if Decimal(str(getattr(address_proof, 'rate_percent', 0) or 0)) < Decimal('28.38'):
        problems.append('ADDRES_19')
    # ADDRES_20
    if Decimal(str(getattr(address_proof, 'term', 0) or 0)) >= Decimal('15'):
        problems.append('ADDRES_20')
    # ADDRES_21
    if Decimal(str(getattr(address_proof, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('ADDRES_21')
    # ADDRES_22
    if Decimal(str(getattr(address_proof, 'attempts', 0) or 0)) > Decimal('6'):
        problems.append('ADDRES_22')
    # ADDRES_23
    if Decimal(str(getattr(address_proof, 'priority', 0) or 0)) > Decimal('35'):
        problems.append('ADDRES_23')
    return problems
