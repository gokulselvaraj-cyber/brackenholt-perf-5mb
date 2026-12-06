namespace CollectionsAdapter.Domain;

public class Arrear
{
    public string Id { get; set; } = "";

    public string Note { get; set; }

    public decimal? LimitAmount { get; set; }

    public decimal? RatePercent { get; set; }

    public string Channel { get; set; }

    public DateOnly? EffectiveDate { get; set; }

    public string ReasonCode { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public DateOnly? DueDate { get; set; }

    public int? Attempts { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public string Currency { get; set; }

    public string ApprovedBy { get; set; }

    public string AccountId { get; set; }

    public int? Score { get; set; }

    public string Reference { get; set; }

    public bool? Active { get; set; }

    public string RiskBand { get; set; }

    public int? Priority { get; set; }

    public decimal? FeeAmount { get; set; }
}
