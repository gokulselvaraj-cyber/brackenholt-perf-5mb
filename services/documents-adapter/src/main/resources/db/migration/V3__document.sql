CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.document (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    due_date DATE,
    channel VARCHAR(12),
    approved_by VARCHAR(40),
    region VARCHAR(12),
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    expiry_date DATE,
    effective_date DATE,
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    reference VARCHAR(40),
    term INTEGER,
    attempts INTEGER,
    account_id VARCHAR(40)
);

CREATE INDEX ix_document_note ON documents.document (note);
CREATE INDEX ix_document_due_date ON documents.document (due_date);
