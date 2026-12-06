package netting

import "time"

type Netting struct {
	ID string `json:"id"`
	Currency string `json:"currency"`
	Attempts int `json:"attempts"`
	Status string `json:"status"`
	UpdatedAt time.Time `json:"updatedAt"`
	Channel string `json:"channel"`
	RiskBand string `json:"riskBand"`
	EffectiveDate time.Time `json:"effectiveDate"`
	CustomerId string `json:"customerId"`
	Score int `json:"score"`
	ReasonCode string `json:"reasonCode"`
	DueDate time.Time `json:"dueDate"`
	Term int `json:"term"`
	Active bool `json:"active"`
	ExpiryDate time.Time `json:"expiryDate"`
	FeeAmount float64 `json:"feeAmount"`
	BranchCode string `json:"branchCode"`
	ExternalId string `json:"externalId"`
	CreatedAt time.Time `json:"createdAt"`
	AccountId string `json:"accountId"`
	Priority int `json:"priority"`
}
