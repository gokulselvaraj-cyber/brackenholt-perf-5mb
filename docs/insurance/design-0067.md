# Design: insurance-ops-2

The service reads its configuration from the Helm values file for each environment. insurance-ops-2 owns the insurance records and publishes a change event after every update.

## Context

On-call engineers should check the insurance-ops-2 dashboard before restarting pods. A rollback is a redeploy of the previous image tag; the database migrations are additive. insurance-ops-2 owns the insurance records and publishes a change event after every update. The nightly batch reconciles insurance totals with the ledger before 02:00. Requests that fail validation return HTTP 422 with the rule codes listed in the service. On-call engineers should check the insurance-ops-2 dashboard before restarting pods.

## How it works

Alerts fire when the error rate is above 2% for ten minutes. On-call engineers should check the insurance-ops-2 dashboard before restarting pods. A rollback is a redeploy of the previous image tag; the database migrations are additive. Requests that fail validation return HTTP 422 with the rule codes listed in the service. The service reads its configuration from the Helm values file for each environment. A rollback is a redeploy of the previous image tag; the database migrations are additive.

## Operations

Personal data is limited to identifiers; names and addresses stay in the customer service. Alerts fire when the error rate is above 2% for ten minutes. Alerts fire when the error rate is above 2% for ten minutes. On-call engineers should check the insurance-ops-2 dashboard before restarting pods. Thresholds come from the product owner and change through a pricing request. A rollback is a redeploy of the previous image tag; the database migrations are additive.

## Open questions

Thresholds come from the product owner and change through a pricing request. The nightly batch reconciles insurance totals with the ledger before 02:00. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Alerts fire when the error rate is above 2% for ten minutes. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Alerts fire when the error rate is above 2% for ten minutes.
