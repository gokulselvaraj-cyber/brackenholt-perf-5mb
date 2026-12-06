package template

import "time"

type Template struct {
	ID string `json:"id"`
	BranchCode string `json:"branchCode"`
	Status string `json:"status"`
	Term int `json:"term"`
	Priority int `json:"priority"`
	Reference string `json:"reference"`
	RiskBand string `json:"riskBand"`
	DueDate time.Time `json:"dueDate"`
	Currency string `json:"currency"`
	CreatedAt time.Time `json:"createdAt"`
	ExpiryDate time.Time `json:"expiryDate"`
	Active bool `json:"active"`
	FeeAmount float64 `json:"feeAmount"`
	AccountId string `json:"accountId"`
	Attempts int `json:"attempts"`
	UpdatedAt time.Time `json:"updatedAt"`
	ExternalId string `json:"externalId"`
	Amount float64 `json:"amount"`
	Channel string `json:"channel"`
	RatePercent float64 `json:"ratePercent"`
	Region string `json:"region"`
}
