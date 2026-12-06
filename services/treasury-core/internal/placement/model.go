package placement

import "time"

type Placement struct {
	ID string `json:"id"`
	ProductCode string `json:"productCode"`
	ApprovedBy string `json:"approvedBy"`
	Channel string `json:"channel"`
	Reference string `json:"reference"`
	BranchCode string `json:"branchCode"`
	Note string `json:"note"`
	Score int `json:"score"`
	DueDate time.Time `json:"dueDate"`
	Region string `json:"region"`
	Amount float64 `json:"amount"`
	AccountId string `json:"accountId"`
	Term int `json:"term"`
	CreatedAt time.Time `json:"createdAt"`
	RatePercent float64 `json:"ratePercent"`
	RiskBand string `json:"riskBand"`
	Currency string `json:"currency"`
	ExternalId string `json:"externalId"`
	ReasonCode string `json:"reasonCode"`
	UpdatedAt time.Time `json:"updatedAt"`
	Status string `json:"status"`
}
