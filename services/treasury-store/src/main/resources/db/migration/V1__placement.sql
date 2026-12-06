CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.placement (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    active BOOLEAN,
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    risk_band VARCHAR(12),
    fee_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    approved_by VARCHAR(40),
    expiry_date DATE,
    amount NUMERIC(14,2),
    due_date DATE
);

CREATE INDEX ix_placement_customer_id ON treasury.placement (customer_id);
CREATE INDEX ix_placement_reason_code ON treasury.placement (reason_code);
