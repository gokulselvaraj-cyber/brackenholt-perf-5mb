# Runbook: onboarding-api

The nightly batch reconciles onboarding totals with the ledger before 02:00. onboarding-api owns the onboarding records and publishes a change event after every update.

## Context

The service reads its configuration from the Helm values file for each environment. onboarding-api owns the onboarding records and publishes a change event after every update. A rollback is a redeploy of the previous image tag; the database migrations are additive. Personal data is limited to identifiers; names and addresses stay in the customer service. Retries use exponential back-off starting at 200 ms, three attempts at most. The service reads its configuration from the Helm values file for each environment.

## How it works

Requests that fail validation return HTTP 422 with the rule codes listed in the service. Thresholds come from the product owner and change through a pricing request. Alerts fire when the error rate is above 2% for ten minutes. onboarding-api owns the onboarding records and publishes a change event after every update. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Retries use exponential back-off starting at 200 ms, three attempts at most.

## Operations

onboarding-api owns the onboarding records and publishes a change event after every update. Thresholds come from the product owner and change through a pricing request. Thresholds come from the product owner and change through a pricing request. On-call engineers should check the onboarding-api dashboard before restarting pods. On-call engineers should check the onboarding-api dashboard before restarting pods. onboarding-api owns the onboarding records and publishes a change event after every update.

## Open questions

A rollback is a redeploy of the previous image tag; the database migrations are additive. Personal data is limited to identifiers; names and addresses stay in the customer service. onboarding-api owns the onboarding records and publishes a change event after every update. The service reads its configuration from the Helm values file for each environment. Personal data is limited to identifiers; names and addresses stay in the customer service. The nightly batch reconciles onboarding totals with the ledger before 02:00.
