namespace DocumentsOps.Domain;

public class Document
{
    public string Id { get; set; } = "";

    public int? Attempts { get; set; }

    public string Note { get; set; }

    public DateOnly? EffectiveDate { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public string ApprovedBy { get; set; }

    public string RiskBand { get; set; }

    public int? Priority { get; set; }

    public int? Score { get; set; }

    public string Channel { get; set; }

    public string Status { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public decimal? Amount { get; set; }

    public int? Term { get; set; }

    public string Region { get; set; }

    public DateOnly? DueDate { get; set; }

    public string ReasonCode { get; set; }

    public bool? Active { get; set; }

    public string ProductCode { get; set; }

    public decimal? FeeAmount { get; set; }

    public string CustomerId { get; set; }
}
