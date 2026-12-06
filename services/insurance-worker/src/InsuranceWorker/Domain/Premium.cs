namespace InsuranceWorker.Domain;

public class Premium
{
    public string Id { get; set; } = "";

    public DateOnly? ExpiryDate { get; set; }

    public string ExternalId { get; set; }

    public decimal? LimitAmount { get; set; }

    public string ReasonCode { get; set; }

    public string BranchCode { get; set; }

    public string CustomerId { get; set; }

    public string Currency { get; set; }

    public int? Attempts { get; set; }

    public int? Term { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public string Region { get; set; }

    public decimal? Amount { get; set; }

    public string Channel { get; set; }

    public string AccountId { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public bool? Active { get; set; }

    public int? Priority { get; set; }

    public string Status { get; set; }

    public string ProductCode { get; set; }

    public int? Score { get; set; }
}
