package writeoff

import "time"

type WriteOff struct {
	ID string `json:"id"`
	Priority int `json:"priority"`
	ExternalId string `json:"externalId"`
	Reference string `json:"reference"`
	CustomerId string `json:"customerId"`
	Region string `json:"region"`
	BranchCode string `json:"branchCode"`
	CreatedAt time.Time `json:"createdAt"`
	Amount float64 `json:"amount"`
	Note string `json:"note"`
	Score int `json:"score"`
	FeeAmount float64 `json:"feeAmount"`
	UpdatedAt time.Time `json:"updatedAt"`
	AccountId string `json:"accountId"`
	DueDate time.Time `json:"dueDate"`
	Currency string `json:"currency"`
	RiskBand string `json:"riskBand"`
	Term int `json:"term"`
	Attempts int `json:"attempts"`
	Active bool `json:"active"`
	ProductCode string `json:"productCode"`
}
