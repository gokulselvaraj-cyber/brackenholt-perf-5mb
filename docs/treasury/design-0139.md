# Design: treasury-core

The nightly batch reconciles treasury totals with the ledger before 02:00. Retries use exponential back-off starting at 200 ms, three attempts at most.

## Context

Personal data is limited to identifiers; names and addresses stay in the customer service. treasury-core owns the treasury records and publishes a change event after every update. The nightly batch reconciles treasury totals with the ledger before 02:00. treasury-core owns the treasury records and publishes a change event after every update. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Personal data is limited to identifiers; names and addresses stay in the customer service.

## How it works

Requests that fail validation return HTTP 422 with the rule codes listed in the service. The service reads its configuration from the Helm values file for each environment. Thresholds come from the product owner and change through a pricing request. Thresholds come from the product owner and change through a pricing request. The nightly batch reconciles treasury totals with the ledger before 02:00. Alerts fire when the error rate is above 2% for ten minutes.

## Operations

Personal data is limited to identifiers; names and addresses stay in the customer service. A rollback is a redeploy of the previous image tag; the database migrations are additive. treasury-core owns the treasury records and publishes a change event after every update. Personal data is limited to identifiers; names and addresses stay in the customer service. Personal data is limited to identifiers; names and addresses stay in the customer service. On-call engineers should check the treasury-core dashboard before restarting pods.

## Open questions

Retries use exponential back-off starting at 200 ms, three attempts at most. A rollback is a redeploy of the previous image tag; the database migrations are additive. Retries use exponential back-off starting at 200 ms, three attempts at most. Alerts fire when the error rate is above 2% for ten minutes. On-call engineers should check the treasury-core dashboard before restarting pods. Thresholds come from the product owner and change through a pricing request.
