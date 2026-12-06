namespace TreasuryGateway.Domain;

public class Placement
{
    public string Id { get; set; } = "";

    public string ExternalId { get; set; }

    public string AccountId { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public DateOnly? EffectiveDate { get; set; }

    public string BranchCode { get; set; }

    public string Region { get; set; }

    public string ReasonCode { get; set; }

    public string CustomerId { get; set; }

    public decimal? RatePercent { get; set; }

    public DateOnly? DueDate { get; set; }

    public int? Attempts { get; set; }

    public decimal? FeeAmount { get; set; }

    public decimal? LimitAmount { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public string ApprovedBy { get; set; }

    public string Reference { get; set; }

    public string Note { get; set; }

    public string Channel { get; set; }

    public decimal? Amount { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }
}
