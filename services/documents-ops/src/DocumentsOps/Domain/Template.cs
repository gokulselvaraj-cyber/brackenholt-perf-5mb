namespace DocumentsOps.Domain;

public class Template
{
    public string Id { get; set; } = "";

    public DateTimeOffset? CreatedAt { get; set; }

    public int? Term { get; set; }

    public string Reference { get; set; }

    public string BranchCode { get; set; }

    public string Currency { get; set; }

    public int? Priority { get; set; }

    public string RiskBand { get; set; }

    public int? Attempts { get; set; }

    public DateOnly? EffectiveDate { get; set; }

    public string Status { get; set; }

    public string ApprovedBy { get; set; }

    public string ExternalId { get; set; }

    public string ReasonCode { get; set; }

    public string Channel { get; set; }

    public decimal? RatePercent { get; set; }

    public string Region { get; set; }

    public DateOnly? DueDate { get; set; }

    public decimal? LimitAmount { get; set; }

    public int? Score { get; set; }

    public string ProductCode { get; set; }
}
