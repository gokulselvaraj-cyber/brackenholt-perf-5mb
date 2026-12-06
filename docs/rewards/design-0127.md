# Design: rewards-gateway

Personal data is limited to identifiers; names and addresses stay in the customer service. Requests that fail validation return HTTP 422 with the rule codes listed in the service.

## Context

The nightly batch reconciles rewards totals with the ledger before 02:00. Thresholds come from the product owner and change through a pricing request. On-call engineers should check the rewards-gateway dashboard before restarting pods. Alerts fire when the error rate is above 2% for ten minutes. rewards-gateway owns the rewards records and publishes a change event after every update. The service reads its configuration from the Helm values file for each environment.

## How it works

The service reads its configuration from the Helm values file for each environment. The service reads its configuration from the Helm values file for each environment. On-call engineers should check the rewards-gateway dashboard before restarting pods. Alerts fire when the error rate is above 2% for ten minutes. The service reads its configuration from the Helm values file for each environment. The nightly batch reconciles rewards totals with the ledger before 02:00.

## Operations

Thresholds come from the product owner and change through a pricing request. Retries use exponential back-off starting at 200 ms, three attempts at most. rewards-gateway owns the rewards records and publishes a change event after every update. Retries use exponential back-off starting at 200 ms, three attempts at most. The nightly batch reconciles rewards totals with the ledger before 02:00. The nightly batch reconciles rewards totals with the ledger before 02:00.

## Open questions

Personal data is limited to identifiers; names and addresses stay in the customer service. A rollback is a redeploy of the previous image tag; the database migrations are additive. rewards-gateway owns the rewards records and publishes a change event after every update. The nightly batch reconciles rewards totals with the ledger before 02:00. The nightly batch reconciles rewards totals with the ledger before 02:00. The service reads its configuration from the Helm values file for each environment.
