package adjustment

import "time"

type Adjustment struct {
	ID string `json:"id"`
	ExpiryDate time.Time `json:"expiryDate"`
	DueDate time.Time `json:"dueDate"`
	Attempts int `json:"attempts"`
	Currency string `json:"currency"`
	Status string `json:"status"`
	Priority int `json:"priority"`
	UpdatedAt time.Time `json:"updatedAt"`
	ProductCode string `json:"productCode"`
	Amount float64 `json:"amount"`
	CreatedAt time.Time `json:"createdAt"`
	AccountId string `json:"accountId"`
	Term int `json:"term"`
	Score int `json:"score"`
	RiskBand string `json:"riskBand"`
	ExternalId string `json:"externalId"`
	ApprovedBy string `json:"approvedBy"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Channel string `json:"channel"`
	RatePercent float64 `json:"ratePercent"`
	ReasonCode string `json:"reasonCode"`
}
