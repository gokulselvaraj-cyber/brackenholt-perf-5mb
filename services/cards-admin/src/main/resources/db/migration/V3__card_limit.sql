CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.card_limit (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    priority INTEGER,
    active BOOLEAN,
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    attempts INTEGER,
    score INTEGER,
    due_date DATE,
    external_id VARCHAR(40),
    note VARCHAR(40),
    term INTEGER,
    product_code VARCHAR(40)
);

CREATE INDEX ix_card_limit_approved_by ON cards.card_limit (approved_by);
CREATE INDEX ix_card_limit_branch_code ON cards.card_limit (branch_code);
