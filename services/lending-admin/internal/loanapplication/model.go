package loanapplication

import "time"

type LoanApplication struct {
	ID string `json:"id"`
	RatePercent float64 `json:"ratePercent"`
	Region string `json:"region"`
	Active bool `json:"active"`
	Amount float64 `json:"amount"`
	BranchCode string `json:"branchCode"`
	ProductCode string `json:"productCode"`
	Note string `json:"note"`
	Priority int `json:"priority"`
	Reference string `json:"reference"`
	EffectiveDate time.Time `json:"effectiveDate"`
	LimitAmount float64 `json:"limitAmount"`
	ReasonCode string `json:"reasonCode"`
	Channel string `json:"channel"`
	Score int `json:"score"`
	ExpiryDate time.Time `json:"expiryDate"`
	Currency string `json:"currency"`
	CreatedAt time.Time `json:"createdAt"`
	AccountId string `json:"accountId"`
	DueDate time.Time `json:"dueDate"`
	Term int `json:"term"`
}
