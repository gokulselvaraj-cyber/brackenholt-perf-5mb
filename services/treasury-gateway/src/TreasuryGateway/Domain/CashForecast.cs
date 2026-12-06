namespace TreasuryGateway.Domain;

public class CashForecast
{
    public string Id { get; set; } = "";

    public string Region { get; set; }

    public decimal? Amount { get; set; }

    public string BranchCode { get; set; }

    public string Note { get; set; }

    public int? Term { get; set; }

    public decimal? LimitAmount { get; set; }

    public string Currency { get; set; }

    public decimal? RatePercent { get; set; }

    public bool? Active { get; set; }

    public string ProductCode { get; set; }

    public string Status { get; set; }

    public string Channel { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public int? Attempts { get; set; }

    public string ExternalId { get; set; }

    public string RiskBand { get; set; }

    public string Reference { get; set; }

    public int? Priority { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public string AccountId { get; set; }
}
