namespace LendingPortal.Domain;

public class LoanApplication
{
    public string Id { get; set; } = "";

    public string Reference { get; set; }

    public string Region { get; set; }

    public decimal? RatePercent { get; set; }

    public string ApprovedBy { get; set; }

    public string AccountId { get; set; }

    public DateOnly? EffectiveDate { get; set; }

    public string Channel { get; set; }

    public string Status { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public string BranchCode { get; set; }

    public int? Attempts { get; set; }

    public string Note { get; set; }

    public string CustomerId { get; set; }

    public decimal? Amount { get; set; }

    public bool? Active { get; set; }

    public decimal? FeeAmount { get; set; }

    public string RiskBand { get; set; }

    public string ReasonCode { get; set; }

    public decimal? LimitAmount { get; set; }

    public int? Score { get; set; }
}
