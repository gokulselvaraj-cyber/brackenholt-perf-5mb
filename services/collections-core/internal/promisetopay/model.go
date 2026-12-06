package promisetopay

import "time"

type PromiseToPay struct {
	ID string `json:"id"`
	Score int `json:"score"`
	ReasonCode string `json:"reasonCode"`
	AccountId string `json:"accountId"`
	ProductCode string `json:"productCode"`
	Currency string `json:"currency"`
	UpdatedAt time.Time `json:"updatedAt"`
	Amount float64 `json:"amount"`
	LimitAmount float64 `json:"limitAmount"`
	Term int `json:"term"`
	DueDate time.Time `json:"dueDate"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Reference string `json:"reference"`
	ExpiryDate time.Time `json:"expiryDate"`
	Channel string `json:"channel"`
	FeeAmount float64 `json:"feeAmount"`
	Note string `json:"note"`
	Region string `json:"region"`
	ApprovedBy string `json:"approvedBy"`
	Attempts int `json:"attempts"`
	CustomerId string `json:"customerId"`
}
