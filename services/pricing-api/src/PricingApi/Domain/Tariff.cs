namespace PricingApi.Domain;

public class Tariff
{
    public string Id { get; set; } = "";

    public decimal? Amount { get; set; }

    public bool? Active { get; set; }

    public string ReasonCode { get; set; }

    public string ExternalId { get; set; }

    public string Status { get; set; }

    public string ApprovedBy { get; set; }

    public DateOnly? EffectiveDate { get; set; }

    public string RiskBand { get; set; }

    public string AccountId { get; set; }

    public int? Score { get; set; }

    public int? Priority { get; set; }

    public string Region { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public string Channel { get; set; }

    public decimal? RatePercent { get; set; }

    public string ProductCode { get; set; }

    public string BranchCode { get; set; }

    public decimal? FeeAmount { get; set; }

    public DateOnly? DueDate { get; set; }

    public string Note { get; set; }
}
