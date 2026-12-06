namespace CollectionsAdapter.Domain;

public class ContactAttempt
{
    public string Id { get; set; } = "";

    public DateTimeOffset? UpdatedAt { get; set; }

    public string BranchCode { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public decimal? RatePercent { get; set; }

    public int? Term { get; set; }

    public DateOnly? EffectiveDate { get; set; }

    public string Channel { get; set; }

    public bool? Active { get; set; }

    public string ReasonCode { get; set; }

    public string ExternalId { get; set; }

    public DateOnly? DueDate { get; set; }

    public string Reference { get; set; }

    public string Region { get; set; }

    public string ProductCode { get; set; }

    public string Note { get; set; }

    public string RiskBand { get; set; }

    public string AccountId { get; set; }

    public int? Attempts { get; set; }

    public int? Priority { get; set; }
}
