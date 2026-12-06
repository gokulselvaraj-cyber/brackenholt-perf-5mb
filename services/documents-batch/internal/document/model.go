package document

import "time"

type Document struct {
	ID string `json:"id"`
	RiskBand string `json:"riskBand"`
	AccountId string `json:"accountId"`
	ExpiryDate time.Time `json:"expiryDate"`
	DueDate time.Time `json:"dueDate"`
	CustomerId string `json:"customerId"`
	Channel string `json:"channel"`
	UpdatedAt time.Time `json:"updatedAt"`
	ProductCode string `json:"productCode"`
	Priority int `json:"priority"`
	ReasonCode string `json:"reasonCode"`
	EffectiveDate time.Time `json:"effectiveDate"`
	FeeAmount float64 `json:"feeAmount"`
	Note string `json:"note"`
	Amount float64 `json:"amount"`
	LimitAmount float64 `json:"limitAmount"`
	Currency string `json:"currency"`
	RatePercent float64 `json:"ratePercent"`
	Region string `json:"region"`
	Score int `json:"score"`
	Active bool `json:"active"`
}
