CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.document (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    risk_band VARCHAR(12),
    note VARCHAR(40),
    priority INTEGER,
    expiry_date DATE,
    approved_by VARCHAR(40),
    region VARCHAR(12),
    active BOOLEAN,
    rate_percent NUMERIC(6,3),
    term INTEGER,
    external_id VARCHAR(40),
    due_date DATE,
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    currency VARCHAR(40),
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40)
);

CREATE INDEX ix_document_reason_code ON documents.document (reason_code);
CREATE INDEX ix_document_note ON documents.document (note);
