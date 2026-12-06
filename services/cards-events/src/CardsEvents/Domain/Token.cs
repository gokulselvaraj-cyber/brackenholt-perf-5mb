namespace CardsEvents.Domain;

public class Token
{
    public string Id { get; set; } = "";

    public string BranchCode { get; set; }

    public string Note { get; set; }

    public int? Term { get; set; }

    public decimal? FeeAmount { get; set; }

    public string Status { get; set; }

    public int? Score { get; set; }

    public string Currency { get; set; }

    public string RiskBand { get; set; }

    public decimal? Amount { get; set; }

    public string ProductCode { get; set; }

    public string Channel { get; set; }

    public int? Attempts { get; set; }

    public int? Priority { get; set; }

    public string AccountId { get; set; }

    public string CustomerId { get; set; }

    public string Reference { get; set; }

    public DateOnly? DueDate { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public decimal? RatePercent { get; set; }

    public decimal? LimitAmount { get; set; }
}
