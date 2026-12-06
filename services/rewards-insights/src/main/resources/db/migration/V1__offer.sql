CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.offer (
    id VARCHAR(36) PRIMARY KEY,
    expiry_date DATE,
    term INTEGER,
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    active BOOLEAN,
    amount NUMERIC(14,2),
    note VARCHAR(40),
    created_at TIMESTAMPTZ,
    status VARCHAR(12),
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40),
    reference VARCHAR(40),
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    risk_band VARCHAR(12),
    region VARCHAR(12),
    approved_by VARCHAR(40),
    priority INTEGER
);

CREATE INDEX ix_offer_expiry_date ON rewards.offer (expiry_date);
CREATE INDEX ix_offer_external_id ON rewards.offer (external_id);
