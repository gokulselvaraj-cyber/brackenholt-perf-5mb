CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.authorisation (
    id VARCHAR(36) PRIMARY KEY,
    effective_date DATE,
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    note VARCHAR(40),
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    expiry_date DATE,
    status VARCHAR(12),
    due_date DATE,
    priority INTEGER,
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    region VARCHAR(12),
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    term INTEGER,
    reference VARCHAR(40)
);

CREATE INDEX ix_authorisation_effective_date ON cards.authorisation (effective_date);
CREATE INDEX ix_authorisation_note ON cards.authorisation (note);
