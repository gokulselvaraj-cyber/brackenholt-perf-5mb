package writeoff

import "time"

type WriteOff struct {
	ID string `json:"id"`
	CreatedAt time.Time `json:"createdAt"`
	UpdatedAt time.Time `json:"updatedAt"`
	LimitAmount float64 `json:"limitAmount"`
	RiskBand string `json:"riskBand"`
	Channel string `json:"channel"`
	DueDate time.Time `json:"dueDate"`
	Term int `json:"term"`
	BranchCode string `json:"branchCode"`
	Region string `json:"region"`
	Currency string `json:"currency"`
	Priority int `json:"priority"`
	Score int `json:"score"`
	Amount float64 `json:"amount"`
	Attempts int `json:"attempts"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ProductCode string `json:"productCode"`
	AccountId string `json:"accountId"`
	Reference string `json:"reference"`
	ExternalId string `json:"externalId"`
	ExpiryDate time.Time `json:"expiryDate"`
}
