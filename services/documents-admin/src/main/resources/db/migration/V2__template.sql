CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.template (
    id VARCHAR(36) PRIMARY KEY,
    due_date DATE,
    region VARCHAR(12),
    active BOOLEAN,
    note VARCHAR(40),
    fee_amount NUMERIC(14,2),
    channel VARCHAR(12),
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    branch_code VARCHAR(40),
    effective_date DATE,
    risk_band VARCHAR(12),
    term INTEGER,
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    attempts INTEGER,
    external_id VARCHAR(40),
    currency VARCHAR(40),
    priority INTEGER
);

CREATE INDEX ix_template_due_date ON documents.template (due_date);
CREATE INDEX ix_template_note ON documents.template (note);
