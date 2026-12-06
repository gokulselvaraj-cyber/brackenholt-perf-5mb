package authorisation

import "time"

type Authorisation struct {
	ID string `json:"id"`
	Channel string `json:"channel"`
	RiskBand string `json:"riskBand"`
	Status string `json:"status"`
	Currency string `json:"currency"`
	ProductCode string `json:"productCode"`
	ApprovedBy string `json:"approvedBy"`
	RatePercent float64 `json:"ratePercent"`
	ExpiryDate time.Time `json:"expiryDate"`
	BranchCode string `json:"branchCode"`
	ReasonCode string `json:"reasonCode"`
	AccountId string `json:"accountId"`
	Attempts int `json:"attempts"`
	Active bool `json:"active"`
	Note string `json:"note"`
	Region string `json:"region"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Reference string `json:"reference"`
	Priority int `json:"priority"`
	DueDate time.Time `json:"dueDate"`
	UpdatedAt time.Time `json:"updatedAt"`
}
