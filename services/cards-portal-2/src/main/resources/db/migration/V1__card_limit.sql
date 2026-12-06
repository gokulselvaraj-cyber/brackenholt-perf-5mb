CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.card_limit (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    expiry_date DATE,
    effective_date DATE,
    risk_band VARCHAR(12),
    branch_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    priority INTEGER,
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    approved_by VARCHAR(40),
    reference VARCHAR(40),
    due_date DATE,
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    term INTEGER,
    amount NUMERIC(14,2)
);

CREATE INDEX ix_card_limit_currency ON cards.card_limit (currency);
CREATE INDEX ix_card_limit_expiry_date ON cards.card_limit (expiry_date);
