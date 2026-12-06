namespace LendingPortal.Domain;

public class Drawdown
{
    public string Id { get; set; } = "";

    public DateOnly? ExpiryDate { get; set; }

    public string ExternalId { get; set; }

    public DateOnly? DueDate { get; set; }

    public string BranchCode { get; set; }

    public int? Term { get; set; }

    public string AccountId { get; set; }

    public int? Priority { get; set; }

    public string Status { get; set; }

    public decimal? LimitAmount { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public string Region { get; set; }

    public string RiskBand { get; set; }

    public string Channel { get; set; }

    public string ProductCode { get; set; }

    public int? Score { get; set; }

    public string ApprovedBy { get; set; }

    public int? Attempts { get; set; }

    public string Note { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public bool? Active { get; set; }
}
