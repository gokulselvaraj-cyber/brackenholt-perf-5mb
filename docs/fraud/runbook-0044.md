# Runbook: fraud-jobs

The nightly batch reconciles fraud totals with the ledger before 02:00. A rollback is a redeploy of the previous image tag; the database migrations are additive.

## Context

Alerts fire when the error rate is above 2% for ten minutes. fraud-jobs owns the fraud records and publishes a change event after every update. Personal data is limited to identifiers; names and addresses stay in the customer service. On-call engineers should check the fraud-jobs dashboard before restarting pods. A rollback is a redeploy of the previous image tag; the database migrations are additive. fraud-jobs owns the fraud records and publishes a change event after every update.

## How it works

On-call engineers should check the fraud-jobs dashboard before restarting pods. Personal data is limited to identifiers; names and addresses stay in the customer service. The nightly batch reconciles fraud totals with the ledger before 02:00. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Thresholds come from the product owner and change through a pricing request. On-call engineers should check the fraud-jobs dashboard before restarting pods.

## Operations

Alerts fire when the error rate is above 2% for ten minutes. The service reads its configuration from the Helm values file for each environment. Alerts fire when the error rate is above 2% for ten minutes. Thresholds come from the product owner and change through a pricing request. On-call engineers should check the fraud-jobs dashboard before restarting pods. The service reads its configuration from the Helm values file for each environment.

## Open questions

Alerts fire when the error rate is above 2% for ten minutes. A rollback is a redeploy of the previous image tag; the database migrations are additive. On-call engineers should check the fraud-jobs dashboard before restarting pods. The nightly batch reconciles fraud totals with the ledger before 02:00. Personal data is limited to identifiers; names and addresses stay in the customer service. Retries use exponential back-off starting at 200 ms, three attempts at most.
