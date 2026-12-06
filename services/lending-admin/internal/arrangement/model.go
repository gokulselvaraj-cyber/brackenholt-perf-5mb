package arrangement

import "time"

type Arrangement struct {
	ID string `json:"id"`
	RatePercent float64 `json:"ratePercent"`
	Priority int `json:"priority"`
	ProductCode string `json:"productCode"`
	Currency string `json:"currency"`
	Amount float64 `json:"amount"`
	Status string `json:"status"`
	Term int `json:"term"`
	AccountId string `json:"accountId"`
	ExternalId string `json:"externalId"`
	RiskBand string `json:"riskBand"`
	Score int `json:"score"`
	CustomerId string `json:"customerId"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ExpiryDate time.Time `json:"expiryDate"`
	Attempts int `json:"attempts"`
	DueDate time.Time `json:"dueDate"`
	FeeAmount float64 `json:"feeAmount"`
	Region string `json:"region"`
	BranchCode string `json:"branchCode"`
	Active bool `json:"active"`
}
