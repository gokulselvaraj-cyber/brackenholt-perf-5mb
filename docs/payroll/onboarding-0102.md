# Onboarding: payroll-core

Requests that fail validation return HTTP 422 with the rule codes listed in the service. payroll-core owns the payroll records and publishes a change event after every update.

## Context

The nightly batch reconciles payroll totals with the ledger before 02:00. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Retries use exponential back-off starting at 200 ms, three attempts at most. payroll-core owns the payroll records and publishes a change event after every update. A rollback is a redeploy of the previous image tag; the database migrations are additive. Personal data is limited to identifiers; names and addresses stay in the customer service.

## How it works

The service reads its configuration from the Helm values file for each environment. Alerts fire when the error rate is above 2% for ten minutes. payroll-core owns the payroll records and publishes a change event after every update. Alerts fire when the error rate is above 2% for ten minutes. A rollback is a redeploy of the previous image tag; the database migrations are additive. The service reads its configuration from the Helm values file for each environment.

## Operations

payroll-core owns the payroll records and publishes a change event after every update. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Retries use exponential back-off starting at 200 ms, three attempts at most. Alerts fire when the error rate is above 2% for ten minutes. On-call engineers should check the payroll-core dashboard before restarting pods. Alerts fire when the error rate is above 2% for ten minutes.

## Open questions

On-call engineers should check the payroll-core dashboard before restarting pods. Retries use exponential back-off starting at 200 ms, three attempts at most. A rollback is a redeploy of the previous image tag; the database migrations are additive. Retries use exponential back-off starting at 200 ms, three attempts at most. A rollback is a redeploy of the previous image tag; the database migrations are additive. The service reads its configuration from the Helm values file for each environment.
