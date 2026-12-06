package fxtrade

import "time"

type FxTrade struct {
	ID string `json:"id"`
	ApprovedBy string `json:"approvedBy"`
	Attempts int `json:"attempts"`
	ExternalId string `json:"externalId"`
	LimitAmount float64 `json:"limitAmount"`
	AccountId string `json:"accountId"`
	Active bool `json:"active"`
	CustomerId string `json:"customerId"`
	Reference string `json:"reference"`
	Priority int `json:"priority"`
	FeeAmount float64 `json:"feeAmount"`
	Note string `json:"note"`
	Score int `json:"score"`
	DueDate time.Time `json:"dueDate"`
	Term int `json:"term"`
	Channel string `json:"channel"`
	Amount float64 `json:"amount"`
	RatePercent float64 `json:"ratePercent"`
	EffectiveDate time.Time `json:"effectiveDate"`
	UpdatedAt time.Time `json:"updatedAt"`
	RiskBand string `json:"riskBand"`
}
