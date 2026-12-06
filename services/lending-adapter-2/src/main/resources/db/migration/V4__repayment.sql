CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.repayment (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    approved_by VARCHAR(40),
    product_code VARCHAR(40),
    channel VARCHAR(12),
    risk_band VARCHAR(12),
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    term INTEGER,
    status VARCHAR(12),
    priority INTEGER,
    rate_percent NUMERIC(6,3),
    currency VARCHAR(40),
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    branch_code VARCHAR(40),
    amount NUMERIC(14,2),
    effective_date DATE,
    due_date DATE,
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40)
);

CREATE INDEX ix_repayment_approved_by ON lending.repayment (approved_by);
CREATE INDEX ix_repayment_product_code ON lending.repayment (product_code);
