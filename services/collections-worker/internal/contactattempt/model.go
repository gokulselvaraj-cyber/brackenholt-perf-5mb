package contactattempt

import "time"

type ContactAttempt struct {
	ID string `json:"id"`
	ReasonCode string `json:"reasonCode"`
	CreatedAt time.Time `json:"createdAt"`
	Status string `json:"status"`
	ApprovedBy string `json:"approvedBy"`
	Amount float64 `json:"amount"`
	Attempts int `json:"attempts"`
	ExpiryDate time.Time `json:"expiryDate"`
	UpdatedAt time.Time `json:"updatedAt"`
	FeeAmount float64 `json:"feeAmount"`
	Term int `json:"term"`
	DueDate time.Time `json:"dueDate"`
	Channel string `json:"channel"`
	AccountId string `json:"accountId"`
	LimitAmount float64 `json:"limitAmount"`
	CustomerId string `json:"customerId"`
	Priority int `json:"priority"`
	Region string `json:"region"`
	EffectiveDate time.Time `json:"effectiveDate"`
	BranchCode string `json:"branchCode"`
	RatePercent float64 `json:"ratePercent"`
}
