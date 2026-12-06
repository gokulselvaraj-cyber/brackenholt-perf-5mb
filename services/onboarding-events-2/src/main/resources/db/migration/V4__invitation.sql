CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.invitation (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    created_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    status VARCHAR(12),
    note VARCHAR(40),
    external_id VARCHAR(40),
    region VARCHAR(12),
    expiry_date DATE,
    risk_band VARCHAR(12),
    score INTEGER,
    term INTEGER,
    currency VARCHAR(40),
    effective_date DATE,
    reference VARCHAR(40),
    product_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    approved_by VARCHAR(40),
    channel VARCHAR(12),
    customer_id VARCHAR(40)
);

CREATE INDEX ix_invitation_note ON onboarding.invitation (note);
CREATE INDEX ix_invitation_external_id ON onboarding.invitation (external_id);
