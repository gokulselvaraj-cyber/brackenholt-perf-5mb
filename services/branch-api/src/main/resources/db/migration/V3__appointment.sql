CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.appointment (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    expiry_date DATE,
    amount NUMERIC(14,2),
    attempts INTEGER,
    customer_id VARCHAR(40),
    currency VARCHAR(40),
    channel VARCHAR(12),
    effective_date DATE,
    status VARCHAR(12),
    reference VARCHAR(40),
    note VARCHAR(40),
    external_id VARCHAR(40),
    active BOOLEAN,
    account_id VARCHAR(40),
    due_date DATE,
    created_at TIMESTAMPTZ,
    score INTEGER,
    reason_code VARCHAR(40)
);

CREATE INDEX ix_appointment_expiry_date ON branch.appointment (expiry_date);
CREATE INDEX ix_appointment_customer_id ON branch.appointment (customer_id);
