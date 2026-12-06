CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.mortgage_case (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    amount NUMERIC(14,2),
    active BOOLEAN,
    note VARCHAR(40),
    expiry_date DATE,
    priority INTEGER,
    currency VARCHAR(40),
    effective_date DATE,
    due_date DATE,
    status VARCHAR(12),
    account_id VARCHAR(40),
    channel VARCHAR(12),
    score INTEGER,
    branch_code VARCHAR(40),
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    region VARCHAR(12),
    approved_by VARCHAR(40),
    attempts INTEGER,
    product_code VARCHAR(40)
);

CREATE INDEX ix_mortgage_case_note ON mortgages.mortgage_case (note);
CREATE INDEX ix_mortgage_case_expiry_date ON mortgages.mortgage_case (expiry_date);
