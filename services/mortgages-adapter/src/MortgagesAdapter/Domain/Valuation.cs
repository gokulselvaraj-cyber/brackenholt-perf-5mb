namespace MortgagesAdapter.Domain;

public class Valuation
{
    public string Id { get; set; } = "";

    public string ApprovedBy { get; set; }

    public string BranchCode { get; set; }

    public bool? Active { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public int? Score { get; set; }

    public string AccountId { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public string ReasonCode { get; set; }

    public string Channel { get; set; }

    public int? Attempts { get; set; }

    public string Reference { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public string Note { get; set; }

    public decimal? RatePercent { get; set; }

    public decimal? Amount { get; set; }

    public string Region { get; set; }

    public string ProductCode { get; set; }

    public string RiskBand { get; set; }

    public DateOnly? DueDate { get; set; }

    public decimal? FeeAmount { get; set; }
}
