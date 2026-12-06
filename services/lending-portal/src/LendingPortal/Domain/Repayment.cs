namespace LendingPortal.Domain;

public class Repayment
{
    public string Id { get; set; } = "";

    public decimal? LimitAmount { get; set; }

    public string Currency { get; set; }

    public string ApprovedBy { get; set; }

    public string AccountId { get; set; }

    public string ExternalId { get; set; }

    public string ProductCode { get; set; }

    public decimal? Amount { get; set; }

    public string BranchCode { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public int? Score { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public DateOnly? DueDate { get; set; }

    public int? Attempts { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public decimal? RatePercent { get; set; }

    public string Region { get; set; }

    public string Channel { get; set; }

    public DateOnly? EffectiveDate { get; set; }

    public string Note { get; set; }

    public int? Term { get; set; }
}
