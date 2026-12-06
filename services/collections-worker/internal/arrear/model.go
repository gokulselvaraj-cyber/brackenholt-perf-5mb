package arrear

import "time"

type Arrear struct {
	ID string `json:"id"`
	Note string `json:"note"`
	Currency string `json:"currency"`
	Status string `json:"status"`
	ReasonCode string `json:"reasonCode"`
	ExternalId string `json:"externalId"`
	Priority int `json:"priority"`
	RatePercent float64 `json:"ratePercent"`
	Attempts int `json:"attempts"`
	Term int `json:"term"`
	Score int `json:"score"`
	EffectiveDate time.Time `json:"effectiveDate"`
	FeeAmount float64 `json:"feeAmount"`
	CreatedAt time.Time `json:"createdAt"`
	CustomerId string `json:"customerId"`
	Amount float64 `json:"amount"`
	Active bool `json:"active"`
	UpdatedAt time.Time `json:"updatedAt"`
	RiskBand string `json:"riskBand"`
	Reference string `json:"reference"`
	Channel string `json:"channel"`
}
