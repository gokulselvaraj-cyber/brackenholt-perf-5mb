package placement

import "time"

type Placement struct {
	ID string `json:"id"`
	Reference string `json:"reference"`
	ReasonCode string `json:"reasonCode"`
	UpdatedAt time.Time `json:"updatedAt"`
	Note string `json:"note"`
	Attempts int `json:"attempts"`
	RatePercent float64 `json:"ratePercent"`
	DueDate time.Time `json:"dueDate"`
	Score int `json:"score"`
	ExpiryDate time.Time `json:"expiryDate"`
	CreatedAt time.Time `json:"createdAt"`
	AccountId string `json:"accountId"`
	Priority int `json:"priority"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Channel string `json:"channel"`
	BranchCode string `json:"branchCode"`
	Term int `json:"term"`
	Status string `json:"status"`
	CustomerId string `json:"customerId"`
	ProductCode string `json:"productCode"`
	Currency string `json:"currency"`
}
