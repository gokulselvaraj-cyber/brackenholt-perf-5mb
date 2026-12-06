CREATE SCHEMA IF NOT EXISTS fraud;

CREATE TABLE fraud.watchlist (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    effective_date DATE,
    term INTEGER,
    attempts INTEGER,
    external_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    currency VARCHAR(40),
    region VARCHAR(12),
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    status VARCHAR(12),
    reference VARCHAR(40),
    branch_code VARCHAR(40),
    due_date DATE,
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    customer_id VARCHAR(40)
);

CREATE INDEX ix_watchlist_note ON fraud.watchlist (note);
CREATE INDEX ix_watchlist_effective_date ON fraud.watchlist (effective_date);
