CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.price_book (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    effective_date DATE,
    term INTEGER,
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    attempts INTEGER,
    created_at TIMESTAMPTZ,
    currency VARCHAR(40),
    priority INTEGER,
    channel VARCHAR(12),
    product_code VARCHAR(40),
    score INTEGER,
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    reference VARCHAR(40)
);

CREATE INDEX ix_price_book_note ON pricing.price_book (note);
CREATE INDEX ix_price_book_effective_date ON pricing.price_book (effective_date);
