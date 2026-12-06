CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.token (
    id VARCHAR(36) PRIMARY KEY,
    branch_code VARCHAR(40),
    note VARCHAR(40),
    channel VARCHAR(12),
    external_id VARCHAR(40),
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    due_date DATE,
    account_id VARCHAR(40),
    expiry_date DATE,
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    active BOOLEAN,
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    priority INTEGER
);

CREATE INDEX ix_token_branch_code ON cards.token (branch_code);
CREATE INDEX ix_token_note ON cards.token (note);
