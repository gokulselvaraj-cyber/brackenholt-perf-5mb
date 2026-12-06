# Runbook: reporting-api

The nightly batch reconciles reporting totals with the ledger before 02:00. On-call engineers should check the reporting-api dashboard before restarting pods.

## Context

The service reads its configuration from the Helm values file for each environment. Requests that fail validation return HTTP 422 with the rule codes listed in the service. On-call engineers should check the reporting-api dashboard before restarting pods. Alerts fire when the error rate is above 2% for ten minutes. Thresholds come from the product owner and change through a pricing request. The nightly batch reconciles reporting totals with the ledger before 02:00.

## How it works

Thresholds come from the product owner and change through a pricing request. A rollback is a redeploy of the previous image tag; the database migrations are additive. The service reads its configuration from the Helm values file for each environment. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Thresholds come from the product owner and change through a pricing request. Alerts fire when the error rate is above 2% for ten minutes.

## Operations

The service reads its configuration from the Helm values file for each environment. Requests that fail validation return HTTP 422 with the rule codes listed in the service. A rollback is a redeploy of the previous image tag; the database migrations are additive. Alerts fire when the error rate is above 2% for ten minutes. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Retries use exponential back-off starting at 200 ms, three attempts at most.

## Open questions

Thresholds come from the product owner and change through a pricing request. On-call engineers should check the reporting-api dashboard before restarting pods. Personal data is limited to identifiers; names and addresses stay in the customer service. The nightly batch reconciles reporting totals with the ledger before 02:00. The nightly batch reconciles reporting totals with the ledger before 02:00. On-call engineers should check the reporting-api dashboard before restarting pods.
