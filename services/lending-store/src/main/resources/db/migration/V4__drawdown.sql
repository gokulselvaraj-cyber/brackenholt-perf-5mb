CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.drawdown (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    currency VARCHAR(40),
    due_date DATE,
    product_code VARCHAR(40),
    score INTEGER,
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ,
    reference VARCHAR(40),
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    priority INTEGER,
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    channel VARCHAR(12),
    expiry_date DATE,
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    branch_code VARCHAR(40)
);

CREATE INDEX ix_drawdown_reason_code ON lending.drawdown (reason_code);
CREATE INDEX ix_drawdown_currency ON lending.drawdown (currency);
