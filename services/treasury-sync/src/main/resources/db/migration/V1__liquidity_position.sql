CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.liquidity_position (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    active BOOLEAN,
    product_code VARCHAR(40),
    external_id VARCHAR(40),
    customer_id VARCHAR(40),
    attempts INTEGER,
    branch_code VARCHAR(40),
    note VARCHAR(40),
    due_date DATE,
    score INTEGER,
    currency VARCHAR(40),
    amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    term INTEGER,
    updated_at TIMESTAMPTZ,
    effective_date DATE,
    region VARCHAR(12),
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_liquidity_position_product_code ON treasury.liquidity_position (product_code);
CREATE INDEX ix_liquidity_position_external_id ON treasury.liquidity_position (external_id);
