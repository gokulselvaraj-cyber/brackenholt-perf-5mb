CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.arrangement (
    id VARCHAR(36) PRIMARY KEY,
    effective_date DATE,
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    rate_percent NUMERIC(6,3),
    region VARCHAR(12),
    term INTEGER,
    score INTEGER,
    reference VARCHAR(40),
    customer_id VARCHAR(40),
    note VARCHAR(40),
    risk_band VARCHAR(12),
    approved_by VARCHAR(40),
    product_code VARCHAR(40),
    channel VARCHAR(12),
    created_at TIMESTAMPTZ,
    expiry_date DATE,
    branch_code VARCHAR(40),
    due_date DATE,
    priority INTEGER
);

CREATE INDEX ix_arrangement_effective_date ON lending.arrangement (effective_date);
CREATE INDEX ix_arrangement_reason_code ON lending.arrangement (reason_code);
