package currencypair

import "time"

type CurrencyPair struct {
	ID string `json:"id"`
	AccountId string `json:"accountId"`
	Currency string `json:"currency"`
	CreatedAt time.Time `json:"createdAt"`
	Amount float64 `json:"amount"`
	Score int `json:"score"`
	Priority int `json:"priority"`
	Channel string `json:"channel"`
	DueDate time.Time `json:"dueDate"`
	Reference string `json:"reference"`
	ExternalId string `json:"externalId"`
	Region string `json:"region"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ProductCode string `json:"productCode"`
	Status string `json:"status"`
	ReasonCode string `json:"reasonCode"`
	CustomerId string `json:"customerId"`
	FeeAmount float64 `json:"feeAmount"`
	ExpiryDate time.Time `json:"expiryDate"`
	RatePercent float64 `json:"ratePercent"`
	Attempts int `json:"attempts"`
}
