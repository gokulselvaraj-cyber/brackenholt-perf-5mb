# Onboarding: insurance-ops

Retries use exponential back-off starting at 200 ms, three attempts at most. The nightly batch reconciles insurance totals with the ledger before 02:00.

## Context

Alerts fire when the error rate is above 2% for ten minutes. The service reads its configuration from the Helm values file for each environment. insurance-ops owns the insurance records and publishes a change event after every update. A rollback is a redeploy of the previous image tag; the database migrations are additive. Thresholds come from the product owner and change through a pricing request. Requests that fail validation return HTTP 422 with the rule codes listed in the service.

## How it works

Thresholds come from the product owner and change through a pricing request. The service reads its configuration from the Helm values file for each environment. Thresholds come from the product owner and change through a pricing request. Alerts fire when the error rate is above 2% for ten minutes. Retries use exponential back-off starting at 200 ms, three attempts at most. Alerts fire when the error rate is above 2% for ten minutes.

## Operations

On-call engineers should check the insurance-ops dashboard before restarting pods. Retries use exponential back-off starting at 200 ms, three attempts at most. Alerts fire when the error rate is above 2% for ten minutes. A rollback is a redeploy of the previous image tag; the database migrations are additive. Personal data is limited to identifiers; names and addresses stay in the customer service. Personal data is limited to identifiers; names and addresses stay in the customer service.

## Open questions

The service reads its configuration from the Helm values file for each environment. insurance-ops owns the insurance records and publishes a change event after every update. A rollback is a redeploy of the previous image tag; the database migrations are additive. Requests that fail validation return HTTP 422 with the rule codes listed in the service. A rollback is a redeploy of the previous image tag; the database migrations are additive. Requests that fail validation return HTTP 422 with the rule codes listed in the service.
