namespace LendingPortal.Domain;

public class CreditDecision
{
    public string Id { get; set; } = "";

    public int? Attempts { get; set; }

    public decimal? FeeAmount { get; set; }

    public int? Score { get; set; }

    public int? Priority { get; set; }

    public string AccountId { get; set; }

    public string Note { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public string ReasonCode { get; set; }

    public string Reference { get; set; }

    public string Currency { get; set; }

    public string ExternalId { get; set; }

    public DateOnly? EffectiveDate { get; set; }

    public decimal? RatePercent { get; set; }

    public string ProductCode { get; set; }

    public DateOnly? DueDate { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public decimal? Amount { get; set; }

    public string Status { get; set; }

    public string CustomerId { get; set; }

    public decimal? LimitAmount { get; set; }
}
