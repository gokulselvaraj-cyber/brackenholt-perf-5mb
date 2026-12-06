namespace PricingApi.Domain;

public class Bundle
{
    public string Id { get; set; } = "";

    public string ProductCode { get; set; }

    public int? Attempts { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public DateOnly? DueDate { get; set; }

    public string Note { get; set; }

    public decimal? Amount { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public string Channel { get; set; }

    public string AccountId { get; set; }

    public string ExternalId { get; set; }

    public decimal? LimitAmount { get; set; }

    public DateOnly? EffectiveDate { get; set; }

    public bool? Active { get; set; }

    public int? Term { get; set; }

    public string Currency { get; set; }

    public int? Priority { get; set; }

    public string ReasonCode { get; set; }

    public string BranchCode { get; set; }

    public string CustomerId { get; set; }

    public string Region { get; set; }
}
