package referral

import "time"

type Referral struct {
	ID string `json:"id"`
	DueDate time.Time `json:"dueDate"`
	ExternalId string `json:"externalId"`
	Term int `json:"term"`
	CustomerId string `json:"customerId"`
	Region string `json:"region"`
	FeeAmount float64 `json:"feeAmount"`
	Attempts int `json:"attempts"`
	Reference string `json:"reference"`
	ExpiryDate time.Time `json:"expiryDate"`
	RatePercent float64 `json:"ratePercent"`
	Priority int `json:"priority"`
	CreatedAt time.Time `json:"createdAt"`
	Active bool `json:"active"`
	Currency string `json:"currency"`
	ApprovedBy string `json:"approvedBy"`
	RiskBand string `json:"riskBand"`
	Amount float64 `json:"amount"`
	LimitAmount float64 `json:"limitAmount"`
	EffectiveDate time.Time `json:"effectiveDate"`
	AccountId string `json:"accountId"`
}
