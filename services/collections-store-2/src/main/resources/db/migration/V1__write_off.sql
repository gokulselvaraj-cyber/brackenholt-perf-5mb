CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.write_off (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    external_id VARCHAR(40),
    channel VARCHAR(12),
    updated_at TIMESTAMPTZ,
    score INTEGER,
    reference VARCHAR(40),
    reason_code VARCHAR(40),
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    priority INTEGER,
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    expiry_date DATE,
    fee_amount NUMERIC(14,2),
    term INTEGER,
    created_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    due_date DATE,
    risk_band VARCHAR(12),
    effective_date DATE
);

CREATE INDEX ix_write_off_external_id ON collections.write_off (external_id);
CREATE INDEX ix_write_off_reference ON collections.write_off (reference);
