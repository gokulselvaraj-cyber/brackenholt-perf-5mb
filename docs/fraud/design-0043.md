# Design: fraud-insights

Retries use exponential back-off starting at 200 ms, three attempts at most. The service reads its configuration from the Helm values file for each environment.

## Context

On-call engineers should check the fraud-insights dashboard before restarting pods. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Alerts fire when the error rate is above 2% for ten minutes. On-call engineers should check the fraud-insights dashboard before restarting pods. Requests that fail validation return HTTP 422 with the rule codes listed in the service. The nightly batch reconciles fraud totals with the ledger before 02:00.

## How it works

Alerts fire when the error rate is above 2% for ten minutes. A rollback is a redeploy of the previous image tag; the database migrations are additive. fraud-insights owns the fraud records and publishes a change event after every update. Personal data is limited to identifiers; names and addresses stay in the customer service. The service reads its configuration from the Helm values file for each environment. Thresholds come from the product owner and change through a pricing request.

## Operations

On-call engineers should check the fraud-insights dashboard before restarting pods. The nightly batch reconciles fraud totals with the ledger before 02:00. The service reads its configuration from the Helm values file for each environment. The service reads its configuration from the Helm values file for each environment. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Thresholds come from the product owner and change through a pricing request.

## Open questions

Alerts fire when the error rate is above 2% for ten minutes. Alerts fire when the error rate is above 2% for ten minutes. The service reads its configuration from the Helm values file for each environment. The nightly batch reconciles fraud totals with the ledger before 02:00. The service reads its configuration from the Helm values file for each environment. Thresholds come from the product owner and change through a pricing request.
