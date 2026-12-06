namespace FxAdmin.Domain;

public class Confirmation
{
    public string Id { get; set; } = "";

    public string ApprovedBy { get; set; }

    public string ExternalId { get; set; }

    public string Status { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public int? Term { get; set; }

    public string ProductCode { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public string BranchCode { get; set; }

    public int? Score { get; set; }

    public string AccountId { get; set; }

    public string Currency { get; set; }

    public decimal? RatePercent { get; set; }

    public DateOnly? EffectiveDate { get; set; }

    public string Note { get; set; }

    public string ReasonCode { get; set; }

    public bool? Active { get; set; }

    public decimal? LimitAmount { get; set; }

    public int? Priority { get; set; }

    public string Reference { get; set; }

    public string Region { get; set; }
}
