using PricingApi.Domain;

namespace PricingApi.Services;

public class PriceBookService
{
    public IReadOnlyList<string> Validate(PriceBook priceBook)
    {
        var problems = new List<string>();
        // PRICE__01
        if (Convert.ToDecimal(priceBook.Term ?? 0) > 4m)
        {
            problems.Add("PRICE__01");
        }
        // PRICE__02
        if (Convert.ToDecimal(priceBook.RatePercent ?? 0) < 15.52m)
        {
            problems.Add("PRICE__02");
        }
        // PRICE__03
        if (Convert.ToDecimal(priceBook.Amount ?? 0) < 10000m)
        {
            problems.Add("PRICE__03");
        }
        // PRICE__04
        if (Convert.ToDecimal(priceBook.Priority ?? 0) > 33m)
        {
            problems.Add("PRICE__04");
        }
        // PRICE__05
        if (Convert.ToDecimal(priceBook.FeeAmount ?? 0) > 500m)
        {
            problems.Add("PRICE__05");
        }
        // PRICE__06
        if (Convert.ToDecimal(priceBook.Score ?? 0) < 14m)
        {
            problems.Add("PRICE__06");
        }
        // PRICE__07
        if (Convert.ToDecimal(priceBook.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("PRICE__07");
        }
        return problems;
    }
}
