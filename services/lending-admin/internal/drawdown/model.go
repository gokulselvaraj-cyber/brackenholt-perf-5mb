package drawdown

import "time"

type Drawdown struct {
	ID string `json:"id"`
	RatePercent float64 `json:"ratePercent"`
	Active bool `json:"active"`
	Term int `json:"term"`
	Score int `json:"score"`
	Attempts int `json:"attempts"`
	Currency string `json:"currency"`
	ExternalId string `json:"externalId"`
	ExpiryDate time.Time `json:"expiryDate"`
	ProductCode string `json:"productCode"`
	Amount float64 `json:"amount"`
	CustomerId string `json:"customerId"`
	CreatedAt time.Time `json:"createdAt"`
	Region string `json:"region"`
	AccountId string `json:"accountId"`
	RiskBand string `json:"riskBand"`
	DueDate time.Time `json:"dueDate"`
	Note string `json:"note"`
	BranchCode string `json:"branchCode"`
	FeeAmount float64 `json:"feeAmount"`
	Channel string `json:"channel"`
}
