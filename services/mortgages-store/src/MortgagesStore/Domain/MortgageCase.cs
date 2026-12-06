namespace MortgagesStore.Domain;

public class MortgageCase
{
    public string Id { get; set; } = "";

    public string Reference { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public int? Attempts { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public string AccountId { get; set; }

    public string Channel { get; set; }

    public decimal? FeeAmount { get; set; }

    public string Note { get; set; }

    public DateOnly? EffectiveDate { get; set; }

    public bool? Active { get; set; }

    public string ApprovedBy { get; set; }

    public string CustomerId { get; set; }

    public string RiskBand { get; set; }

    public string Region { get; set; }

    public int? Term { get; set; }

    public string ReasonCode { get; set; }

    public int? Priority { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public decimal? RatePercent { get; set; }

    public decimal? Amount { get; set; }
}
