CREATE SCHEMA IF NOT EXISTS reconciliation;

CREATE TABLE reconciliation.adjustment (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    product_code VARCHAR(40),
    due_date DATE,
    customer_id VARCHAR(40),
    status VARCHAR(12),
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    region VARCHAR(12),
    term INTEGER,
    expiry_date DATE,
    currency VARCHAR(40),
    external_id VARCHAR(40),
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    score INTEGER,
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    priority INTEGER
);

CREATE INDEX ix_adjustment_note ON reconciliation.adjustment (note);
CREATE INDEX ix_adjustment_product_code ON reconciliation.adjustment (product_code);
