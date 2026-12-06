package retentionrule

import "time"

type RetentionRule struct {
	ID string `json:"id"`
	BranchCode string `json:"branchCode"`
	FeeAmount float64 `json:"feeAmount"`
	RatePercent float64 `json:"ratePercent"`
	Currency string `json:"currency"`
	ExternalId string `json:"externalId"`
	Region string `json:"region"`
	Status string `json:"status"`
	ProductCode string `json:"productCode"`
	ApprovedBy string `json:"approvedBy"`
	Note string `json:"note"`
	CreatedAt time.Time `json:"createdAt"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ExpiryDate time.Time `json:"expiryDate"`
	Score int `json:"score"`
	Channel string `json:"channel"`
	ReasonCode string `json:"reasonCode"`
	Amount float64 `json:"amount"`
	Term int `json:"term"`
	Reference string `json:"reference"`
	AccountId string `json:"accountId"`
}
