package cashforecast

import "time"

type CashForecast struct {
	ID string `json:"id"`
	RatePercent float64 `json:"ratePercent"`
	Channel string `json:"channel"`
	ReasonCode string `json:"reasonCode"`
	BranchCode string `json:"branchCode"`
	CustomerId string `json:"customerId"`
	AccountId string `json:"accountId"`
	FeeAmount float64 `json:"feeAmount"`
	ExpiryDate time.Time `json:"expiryDate"`
	Note string `json:"note"`
	LimitAmount float64 `json:"limitAmount"`
	Priority int `json:"priority"`
	CreatedAt time.Time `json:"createdAt"`
	Amount float64 `json:"amount"`
	ApprovedBy string `json:"approvedBy"`
	DueDate time.Time `json:"dueDate"`
	ExternalId string `json:"externalId"`
	ProductCode string `json:"productCode"`
	RiskBand string `json:"riskBand"`
	Score int `json:"score"`
	Term int `json:"term"`
}
