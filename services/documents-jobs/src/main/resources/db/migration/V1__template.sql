CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.template (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    reference VARCHAR(40),
    customer_id VARCHAR(40),
    risk_band VARCHAR(12),
    priority INTEGER,
    score INTEGER,
    branch_code VARCHAR(40),
    amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    due_date DATE,
    product_code VARCHAR(40),
    active BOOLEAN,
    currency VARCHAR(40),
    fee_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    limit_amount NUMERIC(14,2),
    expiry_date DATE
);

CREATE INDEX ix_template_reference ON documents.template (reference);
CREATE INDEX ix_template_customer_id ON documents.template (customer_id);
