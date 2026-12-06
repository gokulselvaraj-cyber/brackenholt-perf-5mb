package contactattempt

import "time"

type ContactAttempt struct {
	ID string `json:"id"`
	CreatedAt time.Time `json:"createdAt"`
	Term int `json:"term"`
	Attempts int `json:"attempts"`
	ExternalId string `json:"externalId"`
	Score int `json:"score"`
	FeeAmount float64 `json:"feeAmount"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Channel string `json:"channel"`
	ExpiryDate time.Time `json:"expiryDate"`
	ReasonCode string `json:"reasonCode"`
	ProductCode string `json:"productCode"`
	RiskBand string `json:"riskBand"`
	Region string `json:"region"`
	LimitAmount float64 `json:"limitAmount"`
	Note string `json:"note"`
	UpdatedAt time.Time `json:"updatedAt"`
	DueDate time.Time `json:"dueDate"`
	ApprovedBy string `json:"approvedBy"`
	BranchCode string `json:"branchCode"`
	Status string `json:"status"`
}
