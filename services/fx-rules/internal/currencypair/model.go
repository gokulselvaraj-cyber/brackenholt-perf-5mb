package currencypair

import "time"

type CurrencyPair struct {
	ID string `json:"id"`
	ApprovedBy string `json:"approvedBy"`
	Score int `json:"score"`
	ProductCode string `json:"productCode"`
	Active bool `json:"active"`
	RiskBand string `json:"riskBand"`
	Status string `json:"status"`
	Amount float64 `json:"amount"`
	DueDate time.Time `json:"dueDate"`
	RatePercent float64 `json:"ratePercent"`
	Note string `json:"note"`
	Channel string `json:"channel"`
	LimitAmount float64 `json:"limitAmount"`
	Attempts int `json:"attempts"`
	ExpiryDate time.Time `json:"expiryDate"`
	Priority int `json:"priority"`
	FeeAmount float64 `json:"feeAmount"`
	Reference string `json:"reference"`
	AccountId string `json:"accountId"`
	ExternalId string `json:"externalId"`
	CreatedAt time.Time `json:"createdAt"`
}
