namespace MortgagesAdapter.Domain;

public class Product
{
    public string Id { get; set; } = "";

    public string ProductCode { get; set; }

    public int? Priority { get; set; }

    public decimal? Amount { get; set; }

    public string RiskBand { get; set; }

    public string BranchCode { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public string Channel { get; set; }

    public string CustomerId { get; set; }

    public string AccountId { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public decimal? RatePercent { get; set; }

    public string Currency { get; set; }

    public int? Term { get; set; }

    public string Region { get; set; }

    public string Reference { get; set; }

    public string Status { get; set; }

    public bool? Active { get; set; }

    public DateOnly? EffectiveDate { get; set; }

    public int? Score { get; set; }

    public string ExternalId { get; set; }
}
