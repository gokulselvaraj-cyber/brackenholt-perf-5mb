CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.valuation (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    effective_date DATE,
    channel VARCHAR(12),
    note VARCHAR(40),
    score INTEGER,
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    term INTEGER,
    created_at TIMESTAMPTZ,
    due_date DATE,
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    currency VARCHAR(40),
    status VARCHAR(12),
    external_id VARCHAR(40),
    active BOOLEAN,
    amount NUMERIC(14,2)
);

CREATE INDEX ix_valuation_effective_date ON mortgages.valuation (effective_date);
CREATE INDEX ix_valuation_note ON mortgages.valuation (note);
