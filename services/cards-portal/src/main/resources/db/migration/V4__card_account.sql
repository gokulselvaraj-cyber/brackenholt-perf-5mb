CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.card_account (
    id VARCHAR(36) PRIMARY KEY,
    branch_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    term INTEGER,
    due_date DATE,
    reference VARCHAR(40),
    currency VARCHAR(40),
    effective_date DATE,
    external_id VARCHAR(40),
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    expiry_date DATE,
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    attempts INTEGER,
    approved_by VARCHAR(40),
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_card_account_branch_code ON cards.card_account (branch_code);
CREATE INDEX ix_card_account_due_date ON cards.card_account (due_date);
