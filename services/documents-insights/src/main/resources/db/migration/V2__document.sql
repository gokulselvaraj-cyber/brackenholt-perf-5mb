CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.document (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    customer_id VARCHAR(40),
    active BOOLEAN,
    product_code VARCHAR(40),
    due_date DATE,
    approved_by VARCHAR(40),
    channel VARCHAR(12),
    reference VARCHAR(40),
    term INTEGER,
    expiry_date DATE,
    effective_date DATE,
    limit_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    fee_amount NUMERIC(14,2),
    status VARCHAR(12),
    amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    attempts INTEGER
);

CREATE INDEX ix_document_external_id ON documents.document (external_id);
CREATE INDEX ix_document_customer_id ON documents.document (customer_id);
