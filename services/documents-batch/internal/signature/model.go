package signature

import "time"

type Signature struct {
	ID string `json:"id"`
	CustomerId string `json:"customerId"`
	FeeAmount float64 `json:"feeAmount"`
	AccountId string `json:"accountId"`
	Amount float64 `json:"amount"`
	RatePercent float64 `json:"ratePercent"`
	Score int `json:"score"`
	Note string `json:"note"`
	Priority int `json:"priority"`
	ExpiryDate time.Time `json:"expiryDate"`
	Attempts int `json:"attempts"`
	ProductCode string `json:"productCode"`
	Active bool `json:"active"`
	Region string `json:"region"`
	LimitAmount float64 `json:"limitAmount"`
	ApprovedBy string `json:"approvedBy"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Channel string `json:"channel"`
	Status string `json:"status"`
	ReasonCode string `json:"reasonCode"`
	BranchCode string `json:"branchCode"`
}
