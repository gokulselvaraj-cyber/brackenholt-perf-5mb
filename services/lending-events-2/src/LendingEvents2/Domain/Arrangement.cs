namespace LendingEvents2.Domain;

public class Arrangement
{
    public string Id { get; set; } = "";

    public decimal? RatePercent { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public string ApprovedBy { get; set; }

    public string Region { get; set; }

    public string RiskBand { get; set; }

    public decimal? FeeAmount { get; set; }

    public DateOnly? EffectiveDate { get; set; }

    public string AccountId { get; set; }

    public string ExternalId { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public string BranchCode { get; set; }

    public int? Term { get; set; }

    public string Status { get; set; }

    public string Reference { get; set; }

    public int? Score { get; set; }

    public string Currency { get; set; }

    public bool? Active { get; set; }

    public string ReasonCode { get; set; }

    public int? Priority { get; set; }

    public decimal? LimitAmount { get; set; }
}
