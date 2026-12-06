# Data flow: rewards-sync

Personal data is limited to identifiers; names and addresses stay in the customer service. Retries use exponential back-off starting at 200 ms, three attempts at most.

## Context

Thresholds come from the product owner and change through a pricing request. A rollback is a redeploy of the previous image tag; the database migrations are additive. Personal data is limited to identifiers; names and addresses stay in the customer service. rewards-sync owns the rewards records and publishes a change event after every update. The service reads its configuration from the Helm values file for each environment. Requests that fail validation return HTTP 422 with the rule codes listed in the service.

## How it works

rewards-sync owns the rewards records and publishes a change event after every update. Requests that fail validation return HTTP 422 with the rule codes listed in the service. The nightly batch reconciles rewards totals with the ledger before 02:00. rewards-sync owns the rewards records and publishes a change event after every update. The nightly batch reconciles rewards totals with the ledger before 02:00. rewards-sync owns the rewards records and publishes a change event after every update.

## Operations

Thresholds come from the product owner and change through a pricing request. The service reads its configuration from the Helm values file for each environment. On-call engineers should check the rewards-sync dashboard before restarting pods. The nightly batch reconciles rewards totals with the ledger before 02:00. A rollback is a redeploy of the previous image tag; the database migrations are additive. rewards-sync owns the rewards records and publishes a change event after every update.

## Open questions

On-call engineers should check the rewards-sync dashboard before restarting pods. Personal data is limited to identifiers; names and addresses stay in the customer service. A rollback is a redeploy of the previous image tag; the database migrations are additive. Thresholds come from the product owner and change through a pricing request. Alerts fire when the error rate is above 2% for ten minutes. The nightly batch reconciles rewards totals with the ledger before 02:00.
