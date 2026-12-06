CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.tariff (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    rate_percent NUMERIC(6,3),
    external_id VARCHAR(40),
    note VARCHAR(40),
    risk_band VARCHAR(12),
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    due_date DATE,
    expiry_date DATE,
    account_id VARCHAR(40),
    priority INTEGER,
    approved_by VARCHAR(40),
    term INTEGER,
    score INTEGER,
    customer_id VARCHAR(40)
);

CREATE INDEX ix_tariff_branch_code ON pricing.tariff (branch_code);
CREATE INDEX ix_tariff_currency ON pricing.tariff (currency);
