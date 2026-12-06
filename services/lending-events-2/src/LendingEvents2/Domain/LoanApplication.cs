namespace LendingEvents2.Domain;

public class LoanApplication
{
    public string Id { get; set; } = "";

    public DateTimeOffset? CreatedAt { get; set; }

    public string AccountId { get; set; }

    public string ReasonCode { get; set; }

    public string Status { get; set; }

    public string Note { get; set; }

    public string ExternalId { get; set; }

    public int? Priority { get; set; }

    public decimal? LimitAmount { get; set; }

    public DateOnly? DueDate { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public string Reference { get; set; }

    public string Channel { get; set; }

    public bool? Active { get; set; }

    public string Region { get; set; }

    public string RiskBand { get; set; }

    public string ApprovedBy { get; set; }

    public decimal? Amount { get; set; }

    public decimal? FeeAmount { get; set; }

    public decimal? RatePercent { get; set; }

    public int? Term { get; set; }
}
