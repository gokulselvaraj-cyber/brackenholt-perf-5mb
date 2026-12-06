CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.document (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    customer_id VARCHAR(40),
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    channel VARCHAR(12),
    region VARCHAR(12),
    reference VARCHAR(40),
    term INTEGER,
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    note VARCHAR(40),
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    external_id VARCHAR(40),
    priority INTEGER,
    expiry_date DATE,
    account_id VARCHAR(40),
    branch_code VARCHAR(40)
);

CREATE INDEX ix_document_approved_by ON documents.document (approved_by);
CREATE INDEX ix_document_customer_id ON documents.document (customer_id);
