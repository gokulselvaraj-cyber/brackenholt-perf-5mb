CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.queue (
    id VARCHAR(36) PRIMARY KEY,
    branch_code VARCHAR(40),
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    reference VARCHAR(40),
    due_date DATE,
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    effective_date DATE,
    priority INTEGER,
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    status VARCHAR(12),
    reason_code VARCHAR(40),
    expiry_date DATE,
    rate_percent NUMERIC(6,3),
    note VARCHAR(40),
    active BOOLEAN,
    amount NUMERIC(14,2)
);

CREATE INDEX ix_queue_branch_code ON branch.queue (branch_code);
CREATE INDEX ix_queue_external_id ON branch.queue (external_id);
