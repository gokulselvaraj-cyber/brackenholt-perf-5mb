CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.cash_forecast (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    amount NUMERIC(14,2),
    channel VARCHAR(12),
    external_id VARCHAR(40),
    reference VARCHAR(40),
    branch_code VARCHAR(40),
    status VARCHAR(12),
    active BOOLEAN,
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40),
    note VARCHAR(40),
    effective_date DATE,
    priority INTEGER,
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    account_id VARCHAR(40),
    due_date DATE,
    created_at TIMESTAMPTZ,
    score INTEGER,
    expiry_date DATE
);

CREATE INDEX ix_cash_forecast_external_id ON treasury.cash_forecast (external_id);
CREATE INDEX ix_cash_forecast_reference ON treasury.cash_forecast (reference);
