package matchgroup

import "time"

type MatchGroup struct {
	ID string `json:"id"`
	RiskBand string `json:"riskBand"`
	CreatedAt time.Time `json:"createdAt"`
	AccountId string `json:"accountId"`
	CustomerId string `json:"customerId"`
	Reference string `json:"reference"`
	Channel string `json:"channel"`
	BranchCode string `json:"branchCode"`
	UpdatedAt time.Time `json:"updatedAt"`
	Status string `json:"status"`
	Region string `json:"region"`
	ExpiryDate time.Time `json:"expiryDate"`
	Attempts int `json:"attempts"`
	Priority int `json:"priority"`
	Note string `json:"note"`
	Active bool `json:"active"`
	ProductCode string `json:"productCode"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Term int `json:"term"`
	Currency string `json:"currency"`
	Amount float64 `json:"amount"`
}
