CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.redemption (
    id VARCHAR(36) PRIMARY KEY,
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    approved_by VARCHAR(40),
    branch_code VARCHAR(40),
    due_date DATE,
    active BOOLEAN,
    priority INTEGER,
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    external_id VARCHAR(40),
    channel VARCHAR(12),
    region VARCHAR(12),
    customer_id VARCHAR(40),
    note VARCHAR(40),
    rate_percent NUMERIC(6,3),
    status VARCHAR(12)
);

CREATE INDEX ix_redemption_approved_by ON mortgages.redemption (approved_by);
CREATE INDEX ix_redemption_branch_code ON mortgages.redemption (branch_code);
