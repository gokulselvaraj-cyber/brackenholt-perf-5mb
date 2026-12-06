package invitation

import "time"

type Invitation struct {
	ID string `json:"id"`
	BranchCode string `json:"branchCode"`
	ApprovedBy string `json:"approvedBy"`
	Active bool `json:"active"`
	LimitAmount float64 `json:"limitAmount"`
	Note string `json:"note"`
	DueDate time.Time `json:"dueDate"`
	AccountId string `json:"accountId"`
	Term int `json:"term"`
	ExpiryDate time.Time `json:"expiryDate"`
	ExternalId string `json:"externalId"`
	ProductCode string `json:"productCode"`
	Amount float64 `json:"amount"`
	CustomerId string `json:"customerId"`
	Attempts int `json:"attempts"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Priority int `json:"priority"`
	CreatedAt time.Time `json:"createdAt"`
	RiskBand string `json:"riskBand"`
	Status string `json:"status"`
	Channel string `json:"channel"`
}
