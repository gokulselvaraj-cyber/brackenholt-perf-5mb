CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.settlement (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    due_date DATE,
    created_at TIMESTAMPTZ,
    status VARCHAR(12),
    expiry_date DATE,
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    active BOOLEAN,
    branch_code VARCHAR(40),
    external_id VARCHAR(40),
    region VARCHAR(12),
    amount NUMERIC(14,2),
    term INTEGER,
    risk_band VARCHAR(12),
    product_code VARCHAR(40),
    effective_date DATE,
    reason_code VARCHAR(40),
    score INTEGER
);

CREATE INDEX ix_settlement_reference ON cards.settlement (reference);
CREATE INDEX ix_settlement_due_date ON cards.settlement (due_date);
