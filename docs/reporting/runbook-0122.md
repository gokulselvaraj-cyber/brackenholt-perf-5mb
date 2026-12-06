# Runbook: reporting-store

The service reads its configuration from the Helm values file for each environment. A rollback is a redeploy of the previous image tag; the database migrations are additive.

## Context

The nightly batch reconciles reporting totals with the ledger before 02:00. A rollback is a redeploy of the previous image tag; the database migrations are additive. Alerts fire when the error rate is above 2% for ten minutes. The service reads its configuration from the Helm values file for each environment. Retries use exponential back-off starting at 200 ms, three attempts at most. A rollback is a redeploy of the previous image tag; the database migrations are additive.

## How it works

Thresholds come from the product owner and change through a pricing request. Alerts fire when the error rate is above 2% for ten minutes. Requests that fail validation return HTTP 422 with the rule codes listed in the service. reporting-store owns the reporting records and publishes a change event after every update. The nightly batch reconciles reporting totals with the ledger before 02:00. reporting-store owns the reporting records and publishes a change event after every update.

## Operations

A rollback is a redeploy of the previous image tag; the database migrations are additive. The service reads its configuration from the Helm values file for each environment. A rollback is a redeploy of the previous image tag; the database migrations are additive. The nightly batch reconciles reporting totals with the ledger before 02:00. Retries use exponential back-off starting at 200 ms, three attempts at most. A rollback is a redeploy of the previous image tag; the database migrations are additive.

## Open questions

The nightly batch reconciles reporting totals with the ledger before 02:00. Thresholds come from the product owner and change through a pricing request. The nightly batch reconciles reporting totals with the ledger before 02:00. The service reads its configuration from the Helm values file for each environment. Alerts fire when the error rate is above 2% for ten minutes. Personal data is limited to identifiers; names and addresses stay in the customer service.
