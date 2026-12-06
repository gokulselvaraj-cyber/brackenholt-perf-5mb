# Data flow: lending-insights

On-call engineers should check the lending-insights dashboard before restarting pods. Alerts fire when the error rate is above 2% for ten minutes.

## Context

Retries use exponential back-off starting at 200 ms, three attempts at most. lending-insights owns the lending records and publishes a change event after every update. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Retries use exponential back-off starting at 200 ms, three attempts at most. On-call engineers should check the lending-insights dashboard before restarting pods. The service reads its configuration from the Helm values file for each environment.

## How it works

Thresholds come from the product owner and change through a pricing request. The nightly batch reconciles lending totals with the ledger before 02:00. A rollback is a redeploy of the previous image tag; the database migrations are additive. On-call engineers should check the lending-insights dashboard before restarting pods. The service reads its configuration from the Helm values file for each environment. Requests that fail validation return HTTP 422 with the rule codes listed in the service.

## Operations

Thresholds come from the product owner and change through a pricing request. Personal data is limited to identifiers; names and addresses stay in the customer service. The service reads its configuration from the Helm values file for each environment. Alerts fire when the error rate is above 2% for ten minutes. Personal data is limited to identifiers; names and addresses stay in the customer service. A rollback is a redeploy of the previous image tag; the database migrations are additive.

## Open questions

lending-insights owns the lending records and publishes a change event after every update. The nightly batch reconciles lending totals with the ledger before 02:00. lending-insights owns the lending records and publishes a change event after every update. The nightly batch reconciles lending totals with the ledger before 02:00. Requests that fail validation return HTTP 422 with the rule codes listed in the service. The service reads its configuration from the Helm values file for each environment.
