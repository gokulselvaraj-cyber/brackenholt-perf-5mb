CREATE SCHEMA IF NOT EXISTS fraud;

CREATE TABLE fraud.alert (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    term INTEGER,
    active BOOLEAN,
    priority INTEGER,
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    branch_code VARCHAR(40),
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    status VARCHAR(12),
    expiry_date DATE,
    effective_date DATE,
    channel VARCHAR(12),
    score INTEGER,
    product_code VARCHAR(40)
);

CREATE INDEX ix_alert_external_id ON fraud.alert (external_id);
CREATE INDEX ix_alert_reference ON fraud.alert (reference);
