namespace FxStore.Domain;

public class CurrencyPair
{
    public string Id { get; set; } = "";

    public string Status { get; set; }

    public string Region { get; set; }

    public string Note { get; set; }

    public string CustomerId { get; set; }

    public string ExternalId { get; set; }

    public string Reference { get; set; }

    public string ProductCode { get; set; }

    public int? Term { get; set; }

    public string Currency { get; set; }

    public bool? Active { get; set; }

    public decimal? FeeAmount { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public decimal? LimitAmount { get; set; }

    public DateTimeOffset? UpdatedAt { get; set; }

    public DateOnly? DueDate { get; set; }

    public string AccountId { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public int? Priority { get; set; }

    public string Channel { get; set; }

    public string ReasonCode { get; set; }
}
