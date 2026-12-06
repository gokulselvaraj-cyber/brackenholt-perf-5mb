from decimal import Decimal

from .risk_score import RiskScore


def validate(risk_score: RiskScore) -> list[str]:
    problems: list[str] = []
    # RISK_S_01
    if Decimal(str(getattr(risk_score, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('RISK_S_01')
    # RISK_S_02
    if Decimal(str(getattr(risk_score, 'score', 0) or 0)) >= Decimal('32'):
        problems.append('RISK_S_02')
    # RISK_S_03
    if Decimal(str(getattr(risk_score, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('RISK_S_03')
    # RISK_S_04
    if Decimal(str(getattr(risk_score, 'rate_percent', 0) or 0)) > Decimal('8.46'):
        problems.append('RISK_S_04')
    # RISK_S_05
    if Decimal(str(getattr(risk_score, 'term', 0) or 0)) >= Decimal('20'):
        problems.append('RISK_S_05')
    # RISK_S_06
    if Decimal(str(getattr(risk_score, 'attempts', 0) or 0)) < Decimal('5'):
        problems.append('RISK_S_06')
    # RISK_S_07
    if Decimal(str(getattr(risk_score, 'priority', 0) or 0)) >= Decimal('36'):
        problems.append('RISK_S_07')
    # RISK_S_08
    if Decimal(str(getattr(risk_score, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('RISK_S_08')
    # RISK_S_09
    if Decimal(str(getattr(risk_score, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('RISK_S_09')
    # RISK_S_10
    if Decimal(str(getattr(risk_score, 'score', 0) or 0)) < Decimal('31'):
        problems.append('RISK_S_10')
    # RISK_S_11
    if Decimal(str(getattr(risk_score, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('RISK_S_11')
    # RISK_S_12
    if Decimal(str(getattr(risk_score, 'rate_percent', 0) or 0)) < Decimal('27.73'):
        problems.append('RISK_S_12')
    # RISK_S_13
    if Decimal(str(getattr(risk_score, 'term', 0) or 0)) > Decimal('27'):
        problems.append('RISK_S_13')
    # RISK_S_14
    if Decimal(str(getattr(risk_score, 'attempts', 0) or 0)) >= Decimal('23'):
        problems.append('RISK_S_14')
    # RISK_S_15
    if Decimal(str(getattr(risk_score, 'priority', 0) or 0)) >= Decimal('10'):
        problems.append('RISK_S_15')
    # RISK_S_16
    if Decimal(str(getattr(risk_score, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('RISK_S_16')
    # RISK_S_17
    if Decimal(str(getattr(risk_score, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('RISK_S_17')
    # RISK_S_18
    if Decimal(str(getattr(risk_score, 'score', 0) or 0)) > Decimal('31'):
        problems.append('RISK_S_18')
    # RISK_S_19
    if Decimal(str(getattr(risk_score, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('RISK_S_19')
    # RISK_S_20
    if Decimal(str(getattr(risk_score, 'rate_percent', 0) or 0)) < Decimal('22.36'):
        problems.append('RISK_S_20')
    # RISK_S_21
    if Decimal(str(getattr(risk_score, 'term', 0) or 0)) < Decimal('14'):
        problems.append('RISK_S_21')
    # RISK_S_22
    if Decimal(str(getattr(risk_score, 'attempts', 0) or 0)) < Decimal('36'):
        problems.append('RISK_S_22')
    return problems
