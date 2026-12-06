CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.branch (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    branch_code VARCHAR(40),
    active BOOLEAN,
    account_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    priority INTEGER,
    channel VARCHAR(12),
    reference VARCHAR(40),
    expiry_date DATE,
    score INTEGER,
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    region VARCHAR(12),
    risk_band VARCHAR(12),
    product_code VARCHAR(40),
    customer_id VARCHAR(40),
    status VARCHAR(12),
    effective_date DATE,
    reason_code VARCHAR(40)
);

CREATE INDEX ix_branch_branch_code ON branch.branch (branch_code);
CREATE INDEX ix_branch_account_id ON branch.branch (account_id);
