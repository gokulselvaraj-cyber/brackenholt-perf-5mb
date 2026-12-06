package fxquote

import "time"

type FxQuote struct {
	ID string `json:"id"`
	Status string `json:"status"`
	Score int `json:"score"`
	Reference string `json:"reference"`
	DueDate time.Time `json:"dueDate"`
	ExpiryDate time.Time `json:"expiryDate"`
	LimitAmount float64 `json:"limitAmount"`
	EffectiveDate time.Time `json:"effectiveDate"`
	UpdatedAt time.Time `json:"updatedAt"`
	ExternalId string `json:"externalId"`
	BranchCode string `json:"branchCode"`
	AccountId string `json:"accountId"`
	FeeAmount float64 `json:"feeAmount"`
	Priority int `json:"priority"`
	Region string `json:"region"`
	Term int `json:"term"`
	ReasonCode string `json:"reasonCode"`
	Channel string `json:"channel"`
	CustomerId string `json:"customerId"`
	ProductCode string `json:"productCode"`
	Active bool `json:"active"`
}
