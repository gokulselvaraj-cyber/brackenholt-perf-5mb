CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.appointment (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    note VARCHAR(40),
    currency VARCHAR(40),
    account_id VARCHAR(40),
    attempts INTEGER,
    active BOOLEAN,
    rate_percent NUMERIC(6,3),
    risk_band VARCHAR(12),
    term INTEGER,
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    amount NUMERIC(14,2),
    score INTEGER,
    updated_at TIMESTAMPTZ,
    status VARCHAR(12),
    approved_by VARCHAR(40),
    due_date DATE,
    effective_date DATE,
    reference VARCHAR(40),
    reason_code VARCHAR(40)
);

CREATE INDEX ix_appointment_customer_id ON branch.appointment (customer_id);
CREATE INDEX ix_appointment_note ON branch.appointment (note);
