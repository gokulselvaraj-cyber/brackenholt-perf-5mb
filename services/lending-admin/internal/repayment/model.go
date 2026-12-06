package repayment

import "time"

type Repayment struct {
	ID string `json:"id"`
	Amount float64 `json:"amount"`
	RatePercent float64 `json:"ratePercent"`
	FeeAmount float64 `json:"feeAmount"`
	ApprovedBy string `json:"approvedBy"`
	ReasonCode string `json:"reasonCode"`
	ExpiryDate time.Time `json:"expiryDate"`
	DueDate time.Time `json:"dueDate"`
	Note string `json:"note"`
	Active bool `json:"active"`
	Term int `json:"term"`
	Region string `json:"region"`
	Priority int `json:"priority"`
	RiskBand string `json:"riskBand"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ExternalId string `json:"externalId"`
	LimitAmount float64 `json:"limitAmount"`
	ProductCode string `json:"productCode"`
	Currency string `json:"currency"`
	AccountId string `json:"accountId"`
	Status string `json:"status"`
}
