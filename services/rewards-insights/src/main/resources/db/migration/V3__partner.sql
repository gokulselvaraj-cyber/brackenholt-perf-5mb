CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.partner (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    note VARCHAR(40),
    region VARCHAR(12),
    external_id VARCHAR(40),
    channel VARCHAR(12),
    fee_amount NUMERIC(14,2),
    expiry_date DATE,
    approved_by VARCHAR(40),
    reference VARCHAR(40),
    account_id VARCHAR(40),
    due_date DATE,
    amount NUMERIC(14,2),
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    priority INTEGER
);

CREATE INDEX ix_partner_customer_id ON rewards.partner (customer_id);
CREATE INDEX ix_partner_note ON rewards.partner (note);
