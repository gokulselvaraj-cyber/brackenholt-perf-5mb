namespace MortgagesAdapter.Domain;

public class Redemption
{
    public string Id { get; set; } = "";

    public int? Priority { get; set; }

    public string Note { get; set; }

    public string Reference { get; set; }

    public string RiskBand { get; set; }

    public decimal? RatePercent { get; set; }

    public string Region { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public decimal? Amount { get; set; }

    public DateOnly? DueDate { get; set; }

    public string ExternalId { get; set; }

    public bool? Active { get; set; }

    public string Channel { get; set; }

    public string BranchCode { get; set; }

    public int? Term { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public int? Score { get; set; }

    public int? Attempts { get; set; }

    public decimal? LimitAmount { get; set; }

    public string ProductCode { get; set; }

    public string Currency { get; set; }
}
