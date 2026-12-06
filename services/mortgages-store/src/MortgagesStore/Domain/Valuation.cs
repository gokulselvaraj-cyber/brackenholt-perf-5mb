namespace MortgagesStore.Domain;

public class Valuation
{
    public string Id { get; set; } = "";

    public DateTimeOffset? UpdatedAt { get; set; }

    public int? Attempts { get; set; }

    public string Channel { get; set; }

    public string ProductCode { get; set; }

    public string AccountId { get; set; }

    public DateOnly? DueDate { get; set; }

    public DateOnly? EffectiveDate { get; set; }

    public int? Priority { get; set; }

    public string ExternalId { get; set; }

    public string CustomerId { get; set; }

    public string RiskBand { get; set; }

    public string ReasonCode { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public decimal? LimitAmount { get; set; }

    public int? Score { get; set; }

    public string ApprovedBy { get; set; }

    public string Status { get; set; }

    public string BranchCode { get; set; }

    public decimal? FeeAmount { get; set; }

    public string Reference { get; set; }
}
