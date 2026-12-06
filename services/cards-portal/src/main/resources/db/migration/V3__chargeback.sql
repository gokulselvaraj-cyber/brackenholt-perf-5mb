CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.chargeback (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    term INTEGER,
    branch_code VARCHAR(40),
    product_code VARCHAR(40),
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    effective_date DATE,
    priority INTEGER,
    approved_by VARCHAR(40),
    expiry_date DATE,
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    attempts INTEGER,
    limit_amount NUMERIC(14,2),
    active BOOLEAN,
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    score INTEGER
);

CREATE INDEX ix_chargeback_note ON cards.chargeback (note);
CREATE INDEX ix_chargeback_branch_code ON cards.chargeback (branch_code);
