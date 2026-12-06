namespace OnboardingCore.Domain;

public class AddressProof
{
    public string Id { get; set; } = "";

    public string Status { get; set; }

    public string ReasonCode { get; set; }

    public string AccountId { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public int? Score { get; set; }

    public bool? Active { get; set; }

    public DateOnly? EffectiveDate { get; set; }

    public int? Priority { get; set; }

    public string Currency { get; set; }

    public string ExternalId { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public string Channel { get; set; }

    public DateOnly? DueDate { get; set; }

    public decimal? Amount { get; set; }

    public decimal? RatePercent { get; set; }

    public int? Term { get; set; }

    public string RiskBand { get; set; }

    public string Reference { get; set; }

    public decimal? FeeAmount { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }
}
