package controltotal

import "time"

type ControlTotal struct {
	ID string `json:"id"`
	RatePercent float64 `json:"ratePercent"`
	LimitAmount float64 `json:"limitAmount"`
	Currency string `json:"currency"`
	ApprovedBy string `json:"approvedBy"`
	FeeAmount float64 `json:"feeAmount"`
	Note string `json:"note"`
	ReasonCode string `json:"reasonCode"`
	BranchCode string `json:"branchCode"`
	CreatedAt time.Time `json:"createdAt"`
	Status string `json:"status"`
	Priority int `json:"priority"`
	Amount float64 `json:"amount"`
	Region string `json:"region"`
	UpdatedAt time.Time `json:"updatedAt"`
	ProductCode string `json:"productCode"`
	RiskBand string `json:"riskBand"`
	ExternalId string `json:"externalId"`
	Attempts int `json:"attempts"`
	Active bool `json:"active"`
	ExpiryDate time.Time `json:"expiryDate"`
}
