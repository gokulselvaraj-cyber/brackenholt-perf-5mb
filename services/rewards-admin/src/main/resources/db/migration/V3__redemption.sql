CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.redemption (
    id VARCHAR(36) PRIMARY KEY,
    expiry_date DATE,
    note VARCHAR(40),
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    effective_date DATE,
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    region VARCHAR(12),
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    risk_band VARCHAR(12),
    branch_code VARCHAR(40),
    external_id VARCHAR(40),
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    status VARCHAR(12)
);

CREATE INDEX ix_redemption_expiry_date ON rewards.redemption (expiry_date);
CREATE INDEX ix_redemption_note ON rewards.redemption (note);
