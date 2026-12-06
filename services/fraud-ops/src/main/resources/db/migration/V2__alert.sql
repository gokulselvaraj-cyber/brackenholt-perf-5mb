CREATE SCHEMA IF NOT EXISTS fraud;

CREATE TABLE fraud.alert (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    region VARCHAR(12),
    term INTEGER,
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    reason_code VARCHAR(40),
    account_id VARCHAR(40),
    effective_date DATE,
    active BOOLEAN,
    external_id VARCHAR(40),
    customer_id VARCHAR(40),
    priority INTEGER,
    channel VARCHAR(12),
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    risk_band VARCHAR(12),
    product_code VARCHAR(40)
);

CREATE INDEX ix_alert_currency ON fraud.alert (currency);
CREATE INDEX ix_alert_reason_code ON fraud.alert (reason_code);
