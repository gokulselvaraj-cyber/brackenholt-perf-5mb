package invitation

import "time"

type Invitation struct {
	ID string `json:"id"`
	FeeAmount float64 `json:"feeAmount"`
	Priority int `json:"priority"`
	AccountId string `json:"accountId"`
	Reference string `json:"reference"`
	Region string `json:"region"`
	Channel string `json:"channel"`
	ExternalId string `json:"externalId"`
	BranchCode string `json:"branchCode"`
	Attempts int `json:"attempts"`
	RatePercent float64 `json:"ratePercent"`
	Status string `json:"status"`
	CustomerId string `json:"customerId"`
	ApprovedBy string `json:"approvedBy"`
	Note string `json:"note"`
	UpdatedAt time.Time `json:"updatedAt"`
	Score int `json:"score"`
	Term int `json:"term"`
	ProductCode string `json:"productCode"`
	RiskBand string `json:"riskBand"`
	Amount float64 `json:"amount"`
}
