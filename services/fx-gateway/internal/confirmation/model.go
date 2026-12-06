package confirmation

import "time"

type Confirmation struct {
	ID string `json:"id"`
	Channel string `json:"channel"`
	UpdatedAt time.Time `json:"updatedAt"`
	CreatedAt time.Time `json:"createdAt"`
	Priority int `json:"priority"`
	CustomerId string `json:"customerId"`
	Term int `json:"term"`
	ApprovedBy string `json:"approvedBy"`
	Reference string `json:"reference"`
	Active bool `json:"active"`
	RatePercent float64 `json:"ratePercent"`
	Attempts int `json:"attempts"`
	Status string `json:"status"`
	ExternalId string `json:"externalId"`
	Currency string `json:"currency"`
	Note string `json:"note"`
	LimitAmount float64 `json:"limitAmount"`
	RiskBand string `json:"riskBand"`
	ProductCode string `json:"productCode"`
	DueDate time.Time `json:"dueDate"`
	Score int `json:"score"`
}
