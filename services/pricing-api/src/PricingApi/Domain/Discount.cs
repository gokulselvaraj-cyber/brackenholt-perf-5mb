namespace PricingApi.Domain;

public class Discount
{
    public string Id { get; set; } = "";

    public int? Score { get; set; }

    public decimal? RatePercent { get; set; }

    public string Reference { get; set; }

    public string BranchCode { get; set; }

    public string Status { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public bool? Active { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public int? Term { get; set; }

    public string AccountId { get; set; }

    public int? Priority { get; set; }

    public string Currency { get; set; }

    public string ExternalId { get; set; }

    public DateOnly? DueDate { get; set; }

    public string Channel { get; set; }

    public int? Attempts { get; set; }

    public string Note { get; set; }

    public decimal? LimitAmount { get; set; }

    public string ReasonCode { get; set; }

    public decimal? FeeAmount { get; set; }
}
