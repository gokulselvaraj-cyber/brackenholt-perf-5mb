package cardaccount

import "time"

type CardAccount struct {
	ID string `json:"id"`
	Term int `json:"term"`
	Score int `json:"score"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Amount float64 `json:"amount"`
	ApprovedBy string `json:"approvedBy"`
	UpdatedAt time.Time `json:"updatedAt"`
	CustomerId string `json:"customerId"`
	Active bool `json:"active"`
	Reference string `json:"reference"`
	RatePercent float64 `json:"ratePercent"`
	ProductCode string `json:"productCode"`
	FeeAmount float64 `json:"feeAmount"`
	AccountId string `json:"accountId"`
	Status string `json:"status"`
	ExpiryDate time.Time `json:"expiryDate"`
	CreatedAt time.Time `json:"createdAt"`
	Region string `json:"region"`
	ReasonCode string `json:"reasonCode"`
	DueDate time.Time `json:"dueDate"`
	Currency string `json:"currency"`
}
