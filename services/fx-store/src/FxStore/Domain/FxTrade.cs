namespace FxStore.Domain;

public class FxTrade
{
    public string Id { get; set; } = "";

    public string Note { get; set; }

    public int? Attempts { get; set; }

    public decimal? FeeAmount { get; set; }

    public decimal? RatePercent { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public string RiskBand { get; set; }

    public string BranchCode { get; set; }

    public string CustomerId { get; set; }

    public int? Score { get; set; }

    public string AccountId { get; set; }

    public int? Term { get; set; }

    public string ApprovedBy { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public string ProductCode { get; set; }

    public decimal? Amount { get; set; }

    public string Status { get; set; }

    public string ExternalId { get; set; }

    public string Channel { get; set; }

    public bool? Active { get; set; }

    public string Region { get; set; }
}
