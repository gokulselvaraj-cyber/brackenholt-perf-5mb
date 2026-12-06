package liquidityposition

import "time"

type LiquidityPosition struct {
	ID string `json:"id"`
	UpdatedAt time.Time `json:"updatedAt"`
	RiskBand string `json:"riskBand"`
	DueDate time.Time `json:"dueDate"`
	LimitAmount float64 `json:"limitAmount"`
	ApprovedBy string `json:"approvedBy"`
	BranchCode string `json:"branchCode"`
	Currency string `json:"currency"`
	ExpiryDate time.Time `json:"expiryDate"`
	ExternalId string `json:"externalId"`
	Priority int `json:"priority"`
	ReasonCode string `json:"reasonCode"`
	Amount float64 `json:"amount"`
	Active bool `json:"active"`
	ProductCode string `json:"productCode"`
	Status string `json:"status"`
	CustomerId string `json:"customerId"`
	FeeAmount float64 `json:"feeAmount"`
	CreatedAt time.Time `json:"createdAt"`
	RatePercent float64 `json:"ratePercent"`
	Note string `json:"note"`
}
