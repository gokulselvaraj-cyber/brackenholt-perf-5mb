CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.redemption (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    term INTEGER,
    priority INTEGER,
    score INTEGER,
    attempts INTEGER,
    currency VARCHAR(40),
    reference VARCHAR(40),
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    approved_by VARCHAR(40),
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    note VARCHAR(40),
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    due_date DATE,
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_redemption_currency ON mortgages.redemption (currency);
CREATE INDEX ix_redemption_reference ON mortgages.redemption (reference);
