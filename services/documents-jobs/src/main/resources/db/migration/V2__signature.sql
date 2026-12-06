CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.signature (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    active BOOLEAN,
    region VARCHAR(12),
    note VARCHAR(40),
    term INTEGER,
    external_id VARCHAR(40),
    reason_code VARCHAR(40),
    status VARCHAR(12),
    priority INTEGER,
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    fee_amount NUMERIC(14,2),
    expiry_date DATE,
    score INTEGER,
    rate_percent NUMERIC(6,3),
    branch_code VARCHAR(40)
);

CREATE INDEX ix_signature_customer_id ON documents.signature (customer_id);
CREATE INDEX ix_signature_reference ON documents.signature (reference);
