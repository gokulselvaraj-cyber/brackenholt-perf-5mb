package collateral

import "time"

type Collateral struct {
	ID string `json:"id"`
	Region string `json:"region"`
	RiskBand string `json:"riskBand"`
	LimitAmount float64 `json:"limitAmount"`
	AccountId string `json:"accountId"`
	FeeAmount float64 `json:"feeAmount"`
	Channel string `json:"channel"`
	ExpiryDate time.Time `json:"expiryDate"`
	RatePercent float64 `json:"ratePercent"`
	CustomerId string `json:"customerId"`
	Score int `json:"score"`
	Reference string `json:"reference"`
	Term int `json:"term"`
	UpdatedAt time.Time `json:"updatedAt"`
	ReasonCode string `json:"reasonCode"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ApprovedBy string `json:"approvedBy"`
	Note string `json:"note"`
	ProductCode string `json:"productCode"`
	BranchCode string `json:"branchCode"`
	ExternalId string `json:"externalId"`
}
