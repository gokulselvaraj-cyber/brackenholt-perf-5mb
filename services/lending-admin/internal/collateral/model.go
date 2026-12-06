package collateral

import "time"

type Collateral struct {
	ID string `json:"id"`
	CustomerId string `json:"customerId"`
	AccountId string `json:"accountId"`
	Priority int `json:"priority"`
	CreatedAt time.Time `json:"createdAt"`
	ReasonCode string `json:"reasonCode"`
	Score int `json:"score"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Reference string `json:"reference"`
	Status string `json:"status"`
	DueDate time.Time `json:"dueDate"`
	ExpiryDate time.Time `json:"expiryDate"`
	Note string `json:"note"`
	BranchCode string `json:"branchCode"`
	LimitAmount float64 `json:"limitAmount"`
	Amount float64 `json:"amount"`
	Active bool `json:"active"`
	RatePercent float64 `json:"ratePercent"`
	Region string `json:"region"`
	ProductCode string `json:"productCode"`
	Channel string `json:"channel"`
}
