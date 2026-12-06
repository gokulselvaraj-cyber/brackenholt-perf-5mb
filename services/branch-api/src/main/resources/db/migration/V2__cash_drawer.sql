CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.cash_drawer (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    note VARCHAR(40),
    limit_amount NUMERIC(14,2),
    reference VARCHAR(40),
    effective_date DATE,
    branch_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    status VARCHAR(12),
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    due_date DATE,
    attempts INTEGER,
    expiry_date DATE,
    term INTEGER,
    channel VARCHAR(12)
);

CREATE INDEX ix_cash_drawer_approved_by ON branch.cash_drawer (approved_by);
CREATE INDEX ix_cash_drawer_product_code ON branch.cash_drawer (product_code);
