package counterparty

import "time"

type Counterparty struct {
	ID string `json:"id"`
	Attempts int `json:"attempts"`
	RatePercent float64 `json:"ratePercent"`
	ReasonCode string `json:"reasonCode"`
	Amount float64 `json:"amount"`
	Note string `json:"note"`
	BranchCode string `json:"branchCode"`
	Active bool `json:"active"`
	ApprovedBy string `json:"approvedBy"`
	FeeAmount float64 `json:"feeAmount"`
	Channel string `json:"channel"`
	Priority int `json:"priority"`
	ProductCode string `json:"productCode"`
	LimitAmount float64 `json:"limitAmount"`
	Term int `json:"term"`
	RiskBand string `json:"riskBand"`
	AccountId string `json:"accountId"`
	Status string `json:"status"`
	DueDate time.Time `json:"dueDate"`
	ExpiryDate time.Time `json:"expiryDate"`
	Currency string `json:"currency"`
}
