CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.document (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    region VARCHAR(12),
    branch_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    reference VARCHAR(40),
    product_code VARCHAR(40),
    priority INTEGER,
    customer_id VARCHAR(40),
    attempts INTEGER,
    term INTEGER,
    external_id VARCHAR(40),
    effective_date DATE,
    channel VARCHAR(12),
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    active BOOLEAN
);

CREATE INDEX ix_document_branch_code ON documents.document (branch_code);
CREATE INDEX ix_document_reason_code ON documents.document (reason_code);
