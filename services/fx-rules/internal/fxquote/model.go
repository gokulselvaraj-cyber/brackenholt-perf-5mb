package fxquote

import "time"

type FxQuote struct {
	ID string `json:"id"`
	RatePercent float64 `json:"ratePercent"`
	UpdatedAt time.Time `json:"updatedAt"`
	Term int `json:"term"`
	Note string `json:"note"`
	Reference string `json:"reference"`
	ReasonCode string `json:"reasonCode"`
	LimitAmount float64 `json:"limitAmount"`
	RiskBand string `json:"riskBand"`
	Score int `json:"score"`
	Channel string `json:"channel"`
	CustomerId string `json:"customerId"`
	Priority int `json:"priority"`
	Region string `json:"region"`
	DueDate time.Time `json:"dueDate"`
	ApprovedBy string `json:"approvedBy"`
	BranchCode string `json:"branchCode"`
	Active bool `json:"active"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Attempts int `json:"attempts"`
	Status string `json:"status"`
}
