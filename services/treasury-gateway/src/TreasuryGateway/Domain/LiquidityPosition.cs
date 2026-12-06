namespace TreasuryGateway.Domain;

public class LiquidityPosition
{
    public string Id { get; set; } = "";

    public decimal? RatePercent { get; set; }

    public int? Term { get; set; }

    public string Note { get; set; }

    public string RiskBand { get; set; }

    public int? Score { get; set; }

    public string ProductCode { get; set; }

    public bool? Active { get; set; }

    public string ReasonCode { get; set; }

    public string Region { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public decimal? LimitAmount { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public string ExternalId { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public string BranchCode { get; set; }

    public DateOnly? DueDate { get; set; }

    public string Channel { get; set; }

    public DateOnly? EffectiveDate { get; set; }

    public string Reference { get; set; }

    public string Status { get; set; }
}
