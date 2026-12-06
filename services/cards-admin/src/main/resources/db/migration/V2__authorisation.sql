CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.authorisation (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    status VARCHAR(12),
    score INTEGER,
    amount NUMERIC(14,2),
    term INTEGER,
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    external_id VARCHAR(40),
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    branch_code VARCHAR(40),
    due_date DATE,
    product_code VARCHAR(40),
    risk_band VARCHAR(12),
    note VARCHAR(40),
    reference VARCHAR(40),
    region VARCHAR(12)
);

CREATE INDEX ix_authorisation_effective_date ON cards.authorisation (effective_date);
CREATE INDEX ix_authorisation_currency ON cards.authorisation (currency);
