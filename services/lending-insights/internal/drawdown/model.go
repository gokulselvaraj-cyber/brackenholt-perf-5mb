package drawdown

import "time"

type Drawdown struct {
	ID string `json:"id"`
	Reference string `json:"reference"`
	Channel string `json:"channel"`
	Note string `json:"note"`
	FeeAmount float64 `json:"feeAmount"`
	ReasonCode string `json:"reasonCode"`
	CustomerId string `json:"customerId"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Status string `json:"status"`
	ProductCode string `json:"productCode"`
	Currency string `json:"currency"`
	Term int `json:"term"`
	BranchCode string `json:"branchCode"`
	UpdatedAt time.Time `json:"updatedAt"`
	Score int `json:"score"`
	Priority int `json:"priority"`
	RiskBand string `json:"riskBand"`
	ExpiryDate time.Time `json:"expiryDate"`
	AccountId string `json:"accountId"`
	Amount float64 `json:"amount"`
	LimitAmount float64 `json:"limitAmount"`
}
