CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.collateral (
    id VARCHAR(36) PRIMARY KEY,
    due_date DATE,
    active BOOLEAN,
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    score INTEGER,
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    branch_code VARCHAR(40),
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    note VARCHAR(40),
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    expiry_date DATE,
    risk_band VARCHAR(12),
    term INTEGER,
    reference VARCHAR(40)
);

CREATE INDEX ix_collateral_due_date ON lending.collateral (due_date);
CREATE INDEX ix_collateral_product_code ON lending.collateral (product_code);
