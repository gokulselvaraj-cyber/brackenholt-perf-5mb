# Data flow: treasury-store

Requests that fail validation return HTTP 422 with the rule codes listed in the service. Alerts fire when the error rate is above 2% for ten minutes.

## Context

treasury-store owns the treasury records and publishes a change event after every update. Retries use exponential back-off starting at 200 ms, three attempts at most. On-call engineers should check the treasury-store dashboard before restarting pods. Requests that fail validation return HTTP 422 with the rule codes listed in the service. A rollback is a redeploy of the previous image tag; the database migrations are additive. Thresholds come from the product owner and change through a pricing request.

## How it works

Retries use exponential back-off starting at 200 ms, three attempts at most. A rollback is a redeploy of the previous image tag; the database migrations are additive. The service reads its configuration from the Helm values file for each environment. The nightly batch reconciles treasury totals with the ledger before 02:00. The service reads its configuration from the Helm values file for each environment. Personal data is limited to identifiers; names and addresses stay in the customer service.

## Operations

Requests that fail validation return HTTP 422 with the rule codes listed in the service. On-call engineers should check the treasury-store dashboard before restarting pods. treasury-store owns the treasury records and publishes a change event after every update. The nightly batch reconciles treasury totals with the ledger before 02:00. Alerts fire when the error rate is above 2% for ten minutes. On-call engineers should check the treasury-store dashboard before restarting pods.

## Open questions

Requests that fail validation return HTTP 422 with the rule codes listed in the service. Retries use exponential back-off starting at 200 ms, three attempts at most. The service reads its configuration from the Helm values file for each environment. Retries use exponential back-off starting at 200 ms, three attempts at most. Personal data is limited to identifiers; names and addresses stay in the customer service. treasury-store owns the treasury records and publishes a change event after every update.
