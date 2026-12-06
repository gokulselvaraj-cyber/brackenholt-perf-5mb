# Onboarding: fraud-worker

A rollback is a redeploy of the previous image tag; the database migrations are additive. On-call engineers should check the fraud-worker dashboard before restarting pods.

## Context

On-call engineers should check the fraud-worker dashboard before restarting pods. Thresholds come from the product owner and change through a pricing request. Alerts fire when the error rate is above 2% for ten minutes. Retries use exponential back-off starting at 200 ms, three attempts at most. Personal data is limited to identifiers; names and addresses stay in the customer service. A rollback is a redeploy of the previous image tag; the database migrations are additive.

## How it works

Thresholds come from the product owner and change through a pricing request. fraud-worker owns the fraud records and publishes a change event after every update. Personal data is limited to identifiers; names and addresses stay in the customer service. Personal data is limited to identifiers; names and addresses stay in the customer service. Personal data is limited to identifiers; names and addresses stay in the customer service. The nightly batch reconciles fraud totals with the ledger before 02:00.

## Operations

Thresholds come from the product owner and change through a pricing request. fraud-worker owns the fraud records and publishes a change event after every update. Retries use exponential back-off starting at 200 ms, three attempts at most. Retries use exponential back-off starting at 200 ms, three attempts at most. On-call engineers should check the fraud-worker dashboard before restarting pods. The service reads its configuration from the Helm values file for each environment.

## Open questions

Retries use exponential back-off starting at 200 ms, three attempts at most. On-call engineers should check the fraud-worker dashboard before restarting pods. The service reads its configuration from the Helm values file for each environment. Alerts fire when the error rate is above 2% for ten minutes. Thresholds come from the product owner and change through a pricing request. The nightly batch reconciles fraud totals with the ledger before 02:00.
