# Runbook: branch-gateway

The service reads its configuration from the Helm values file for each environment. Thresholds come from the product owner and change through a pricing request.

## Context

The nightly batch reconciles branch totals with the ledger before 02:00. The service reads its configuration from the Helm values file for each environment. On-call engineers should check the branch-gateway dashboard before restarting pods. Requests that fail validation return HTTP 422 with the rule codes listed in the service. A rollback is a redeploy of the previous image tag; the database migrations are additive. Alerts fire when the error rate is above 2% for ten minutes.

## How it works

The nightly batch reconciles branch totals with the ledger before 02:00. Thresholds come from the product owner and change through a pricing request. The service reads its configuration from the Helm values file for each environment. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Retries use exponential back-off starting at 200 ms, three attempts at most.

## Operations

Alerts fire when the error rate is above 2% for ten minutes. Alerts fire when the error rate is above 2% for ten minutes. Thresholds come from the product owner and change through a pricing request. Alerts fire when the error rate is above 2% for ten minutes. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Thresholds come from the product owner and change through a pricing request.

## Open questions

The service reads its configuration from the Helm values file for each environment. The service reads its configuration from the Helm values file for each environment. Retries use exponential back-off starting at 200 ms, three attempts at most. branch-gateway owns the branch records and publishes a change event after every update. branch-gateway owns the branch records and publishes a change event after every update. Retries use exponential back-off starting at 200 ms, three attempts at most.
