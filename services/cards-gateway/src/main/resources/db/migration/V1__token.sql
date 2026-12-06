CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.token (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    currency VARCHAR(40),
    risk_band VARCHAR(12),
    product_code VARCHAR(40),
    due_date DATE,
    note VARCHAR(40),
    status VARCHAR(12),
    reason_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    score INTEGER,
    active BOOLEAN,
    created_at TIMESTAMPTZ,
    effective_date DATE,
    expiry_date DATE,
    reference VARCHAR(40),
    customer_id VARCHAR(40),
    account_id VARCHAR(40)
);

CREATE INDEX ix_token_external_id ON cards.token (external_id);
CREATE INDEX ix_token_currency ON cards.token (currency);
