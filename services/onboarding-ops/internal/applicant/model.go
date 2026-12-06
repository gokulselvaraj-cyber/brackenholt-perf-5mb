package applicant

import "time"

type Applicant struct {
	ID string `json:"id"`
	Term int `json:"term"`
	ExternalId string `json:"externalId"`
	Attempts int `json:"attempts"`
	DueDate time.Time `json:"dueDate"`
	AccountId string `json:"accountId"`
	Region string `json:"region"`
	Priority int `json:"priority"`
	LimitAmount float64 `json:"limitAmount"`
	CreatedAt time.Time `json:"createdAt"`
	Score int `json:"score"`
	ExpiryDate time.Time `json:"expiryDate"`
	CustomerId string `json:"customerId"`
	ApprovedBy string `json:"approvedBy"`
	Currency string `json:"currency"`
	Active bool `json:"active"`
	BranchCode string `json:"branchCode"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ReasonCode string `json:"reasonCode"`
	RiskBand string `json:"riskBand"`
	Reference string `json:"reference"`
}
