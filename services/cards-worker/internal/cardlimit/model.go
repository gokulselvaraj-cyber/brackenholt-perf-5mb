package cardlimit

import "time"

type CardLimit struct {
	ID string `json:"id"`
	Attempts int `json:"attempts"`
	Active bool `json:"active"`
	FeeAmount float64 `json:"feeAmount"`
	UpdatedAt time.Time `json:"updatedAt"`
	CreatedAt time.Time `json:"createdAt"`
	ProductCode string `json:"productCode"`
	Amount float64 `json:"amount"`
	Currency string `json:"currency"`
	ExpiryDate time.Time `json:"expiryDate"`
	ExternalId string `json:"externalId"`
	Priority int `json:"priority"`
	BranchCode string `json:"branchCode"`
	Score int `json:"score"`
	ReasonCode string `json:"reasonCode"`
	Channel string `json:"channel"`
	AccountId string `json:"accountId"`
	Status string `json:"status"`
	EffectiveDate time.Time `json:"effectiveDate"`
	DueDate time.Time `json:"dueDate"`
	Region string `json:"region"`
}
