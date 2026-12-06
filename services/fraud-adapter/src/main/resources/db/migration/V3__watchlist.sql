CREATE SCHEMA IF NOT EXISTS fraud;

CREATE TABLE fraud.watchlist (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    score INTEGER,
    status VARCHAR(12),
    account_id VARCHAR(40),
    priority INTEGER,
    reason_code VARCHAR(40),
    branch_code VARCHAR(40),
    effective_date DATE,
    currency VARCHAR(40),
    attempts INTEGER,
    term INTEGER,
    reference VARCHAR(40),
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    active BOOLEAN,
    product_code VARCHAR(40),
    region VARCHAR(12),
    customer_id VARCHAR(40),
    channel VARCHAR(12)
);

CREATE INDEX ix_watchlist_account_id ON fraud.watchlist (account_id);
CREATE INDEX ix_watchlist_reason_code ON fraud.watchlist (reason_code);
