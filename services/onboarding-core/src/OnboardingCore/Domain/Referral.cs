namespace OnboardingCore.Domain;

public class Referral
{
    public string Id { get; set; } = "";

    public string CustomerId { get; set; }

    public decimal? LimitAmount { get; set; }

    public decimal? FeeAmount { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public string ApprovedBy { get; set; }

    public string ExternalId { get; set; }

    public decimal? RatePercent { get; set; }

    public DateOnly? EffectiveDate { get; set; }

    public string Currency { get; set; }

    public int? Score { get; set; }

    public string Status { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public int? Attempts { get; set; }

    public string ProductCode { get; set; }

    public string Region { get; set; }

    public string Channel { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public string Reference { get; set; }

    public decimal? Amount { get; set; }

    public bool? Active { get; set; }
}
