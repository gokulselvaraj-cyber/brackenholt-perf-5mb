CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.drawdown (
    id VARCHAR(36) PRIMARY KEY,
    product_code VARCHAR(40),
    note VARCHAR(40),
    attempts INTEGER,
    expiry_date DATE,
    customer_id VARCHAR(40),
    currency VARCHAR(40),
    account_id VARCHAR(40),
    priority INTEGER,
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    score INTEGER,
    branch_code VARCHAR(40),
    due_date DATE,
    status VARCHAR(12),
    term INTEGER
);

CREATE INDEX ix_drawdown_product_code ON lending.drawdown (product_code);
CREATE INDEX ix_drawdown_note ON lending.drawdown (note);
