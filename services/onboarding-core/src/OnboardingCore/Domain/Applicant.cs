namespace OnboardingCore.Domain;

public class Applicant
{
    public string Id { get; set; } = "";

    public decimal? LimitAmount { get; set; }

    public bool? Active { get; set; }

    public int? Term { get; set; }

    public string Region { get; set; }

    public string Status { get; set; }

    public string Currency { get; set; }

    public string CustomerId { get; set; }

    public int? Priority { get; set; }

    public string ProductCode { get; set; }

    public string Reference { get; set; }

    public DateOnly? DueDate { get; set; }

    public DateOnly? EffectiveDate { get; set; }

    public int? Score { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public decimal? RatePercent { get; set; }

    public int? Attempts { get; set; }

    public string ReasonCode { get; set; }

    public string Note { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }
}
