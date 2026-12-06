CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.dispute (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    note VARCHAR(40),
    region VARCHAR(12),
    term INTEGER,
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    reason_code VARCHAR(40),
    currency VARCHAR(40),
    risk_band VARCHAR(12),
    active BOOLEAN,
    channel VARCHAR(12),
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    status VARCHAR(12)
);

CREATE INDEX ix_dispute_external_id ON disputes.dispute (external_id);
CREATE INDEX ix_dispute_note ON disputes.dispute (note);
