CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.authorisation (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    term INTEGER,
    channel VARCHAR(12),
    effective_date DATE,
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    active BOOLEAN,
    risk_band VARCHAR(12),
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    note VARCHAR(40),
    product_code VARCHAR(40),
    external_id VARCHAR(40),
    attempts INTEGER,
    approved_by VARCHAR(40),
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_authorisation_currency ON cards.authorisation (currency);
CREATE INDEX ix_authorisation_effective_date ON cards.authorisation (effective_date);
