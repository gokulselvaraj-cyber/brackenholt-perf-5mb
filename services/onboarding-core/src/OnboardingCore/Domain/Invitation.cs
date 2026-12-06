namespace OnboardingCore.Domain;

public class Invitation
{
    public string Id { get; set; } = "";

    public bool? Active { get; set; }

    public decimal? RatePercent { get; set; }

    public string Channel { get; set; }

    public string ProductCode { get; set; }

    public string ReasonCode { get; set; }

    public string Status { get; set; }

    public int? Attempts { get; set; }

    public string Region { get; set; }

    public decimal? FeeAmount { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public string ApprovedBy { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public decimal? LimitAmount { get; set; }

    public string Note { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public string BranchCode { get; set; }

    public string CustomerId { get; set; }

    public string AccountId { get; set; }

    public string Reference { get; set; }

    public string Currency { get; set; }
}
