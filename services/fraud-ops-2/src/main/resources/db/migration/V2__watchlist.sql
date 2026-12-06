CREATE SCHEMA IF NOT EXISTS fraud;

CREATE TABLE fraud.watchlist (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    product_code VARCHAR(40),
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    expiry_date DATE,
    term INTEGER,
    region VARCHAR(12),
    approved_by VARCHAR(40),
    effective_date DATE,
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    due_date DATE,
    status VARCHAR(12),
    channel VARCHAR(12)
);

CREATE INDEX ix_watchlist_customer_id ON fraud.watchlist (customer_id);
CREATE INDEX ix_watchlist_reason_code ON fraud.watchlist (reason_code);
