namespace CardsEvents.Domain;

public class Chargeback
{
    public string Id { get; set; } = "";

    public decimal? RatePercent { get; set; }

    public string Currency { get; set; }

    public string BranchCode { get; set; }

    public string ReasonCode { get; set; }

    public string CustomerId { get; set; }

    public decimal? Amount { get; set; }

    public string RiskBand { get; set; }

    public decimal? LimitAmount { get; set; }

    public bool? Active { get; set; }

    public string ProductCode { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public DateOnly? EffectiveDate { get; set; }

    public string Note { get; set; }

    public decimal? FeeAmount { get; set; }

    public string Region { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public int? Attempts { get; set; }

    public DateOnly? DueDate { get; set; }

    public string ExternalId { get; set; }

    public string Reference { get; set; }
}
