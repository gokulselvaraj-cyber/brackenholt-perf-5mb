namespace LendingAdapter.Domain;

public class Drawdown
{
    public string Id { get; set; } = "";

    public string ProductCode { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public string ReasonCode { get; set; }

    public string Currency { get; set; }

    public string Reference { get; set; }

    public string Region { get; set; }

    public bool? Active { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public string Status { get; set; }

    public int? Priority { get; set; }

    public string Channel { get; set; }

    public DateOnly? DueDate { get; set; }

    public decimal? LimitAmount { get; set; }

    public int? Attempts { get; set; }

    public decimal? Amount { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public decimal? FeeAmount { get; set; }

    public string AccountId { get; set; }

    public string BranchCode { get; set; }

    public string ApprovedBy { get; set; }
}
