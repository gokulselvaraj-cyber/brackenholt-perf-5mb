namespace FxAdmin.Domain;

public class FxTrade
{
    public string Id { get; set; } = "";

    public decimal? LimitAmount { get; set; }

    public decimal? Amount { get; set; }

    public string Reference { get; set; }

    public string ProductCode { get; set; }

    public string Note { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public string CustomerId { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public string Currency { get; set; }

    public int? Score { get; set; }

    public string ExternalId { get; set; }

    public string ReasonCode { get; set; }

    public string ApprovedBy { get; set; }

    public string BranchCode { get; set; }

    public decimal? FeeAmount { get; set; }

    public decimal? RatePercent { get; set; }

    public string RiskBand { get; set; }

    public int? Term { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public bool? Active { get; set; }
}
