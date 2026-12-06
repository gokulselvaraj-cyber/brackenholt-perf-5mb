package identitycheck

import "time"

type IdentityCheck struct {
	ID string `json:"id"`
	LimitAmount float64 `json:"limitAmount"`
	Amount float64 `json:"amount"`
	ExpiryDate time.Time `json:"expiryDate"`
	RiskBand string `json:"riskBand"`
	EffectiveDate time.Time `json:"effectiveDate"`
	BranchCode string `json:"branchCode"`
	CustomerId string `json:"customerId"`
	Reference string `json:"reference"`
	FeeAmount float64 `json:"feeAmount"`
	UpdatedAt time.Time `json:"updatedAt"`
	Note string `json:"note"`
	Attempts int `json:"attempts"`
	Score int `json:"score"`
	DueDate time.Time `json:"dueDate"`
	Currency string `json:"currency"`
	RatePercent float64 `json:"ratePercent"`
	Channel string `json:"channel"`
	ExternalId string `json:"externalId"`
	Priority int `json:"priority"`
	ProductCode string `json:"productCode"`
}
