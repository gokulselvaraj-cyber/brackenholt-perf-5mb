namespace OnboardingCore.Domain;

public class IdentityCheck
{
    public string Id { get; set; } = "";

    public DateOnly? DueDate { get; set; }

    public string ApprovedBy { get; set; }

    public DateOnly? EffectiveDate { get; set; }

    public string AccountId { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public string Region { get; set; }

    public string ProductCode { get; set; }

    public decimal? RatePercent { get; set; }

    public decimal? FeeAmount { get; set; }

    public string Note { get; set; }

    public int? Priority { get; set; }

    public string CustomerId { get; set; }

    public string Status { get; set; }

    public string ReasonCode { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public int? Score { get; set; }

    public int? Term { get; set; }

    public string RiskBand { get; set; }

    public decimal? Amount { get; set; }
}
