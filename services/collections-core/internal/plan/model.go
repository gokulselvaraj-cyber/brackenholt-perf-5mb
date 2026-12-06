package plan

import "time"

type Plan struct {
	ID string `json:"id"`
	Active bool `json:"active"`
	Region string `json:"region"`
	Reference string `json:"reference"`
	RiskBand string `json:"riskBand"`
	Amount float64 `json:"amount"`
	ProductCode string `json:"productCode"`
	AccountId string `json:"accountId"`
	CustomerId string `json:"customerId"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ReasonCode string `json:"reasonCode"`
	Priority int `json:"priority"`
	Score int `json:"score"`
	Status string `json:"status"`
	Currency string `json:"currency"`
	BranchCode string `json:"branchCode"`
	Attempts int `json:"attempts"`
	ExternalId string `json:"externalId"`
	FeeAmount float64 `json:"feeAmount"`
	Note string `json:"note"`
	ApprovedBy string `json:"approvedBy"`
}
