CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.template (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    effective_date DATE,
    score INTEGER,
    rate_percent NUMERIC(6,3),
    due_date DATE,
    limit_amount NUMERIC(14,2),
    active BOOLEAN,
    expiry_date DATE,
    channel VARCHAR(12),
    branch_code VARCHAR(40),
    term INTEGER,
    reason_code VARCHAR(40),
    region VARCHAR(12),
    external_id VARCHAR(40),
    currency VARCHAR(40),
    account_id VARCHAR(40),
    status VARCHAR(12),
    reference VARCHAR(40)
);

CREATE INDEX ix_template_approved_by ON documents.template (approved_by);
CREATE INDEX ix_template_effective_date ON documents.template (effective_date);
