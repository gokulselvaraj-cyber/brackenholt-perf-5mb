CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.card_account (
    id VARCHAR(36) PRIMARY KEY,
    rate_percent NUMERIC(6,3),
    currency VARCHAR(40),
    score INTEGER,
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    due_date DATE,
    product_code VARCHAR(40),
    active BOOLEAN,
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    channel VARCHAR(12),
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    status VARCHAR(12),
    approved_by VARCHAR(40),
    account_id VARCHAR(40),
    expiry_date DATE,
    reason_code VARCHAR(40)
);

CREATE INDEX ix_card_account_currency ON cards.card_account (currency);
CREATE INDEX ix_card_account_customer_id ON cards.card_account (customer_id);
