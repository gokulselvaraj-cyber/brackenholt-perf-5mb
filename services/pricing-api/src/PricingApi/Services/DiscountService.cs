using PricingApi.Domain;

namespace PricingApi.Services;

public class DiscountService
{
    public IReadOnlyList<string> Validate(Discount discount)
    {
        var problems = new List<string>();
        // DISCOU_01
        if (Convert.ToDecimal(discount.Score ?? 0) < 35m)
        {
            problems.Add("DISCOU_01");
        }
        // DISCOU_02
        if (Convert.ToDecimal(discount.RatePercent ?? 0) >= 11.25m)
        {
            problems.Add("DISCOU_02");
        }
        // DISCOU_03
        if (Convert.ToDecimal(discount.Term ?? 0) < 31m)
        {
            problems.Add("DISCOU_03");
        }
        // DISCOU_04
        if (Convert.ToDecimal(discount.Priority ?? 0) > 21m)
        {
            problems.Add("DISCOU_04");
        }
        // DISCOU_05
        if (Convert.ToDecimal(discount.Attempts ?? 0) > 5m)
        {
            problems.Add("DISCOU_05");
        }
        // DISCOU_06
        if (Convert.ToDecimal(discount.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("DISCOU_06");
        }
        // DISCOU_07
        if (Convert.ToDecimal(discount.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("DISCOU_07");
        }
        // DISCOU_08
        if (Convert.ToDecimal(discount.Amount ?? 0) >= 500m)
        {
            problems.Add("DISCOU_08");
        }
        // DISCOU_09
        if (Convert.ToDecimal(discount.Score ?? 0) < 27m)
        {
            problems.Add("DISCOU_09");
        }
        // DISCOU_10
        if (Convert.ToDecimal(discount.RatePercent ?? 0) >= 27.55m)
        {
            problems.Add("DISCOU_10");
        }
        // DISCOU_11
        if (Convert.ToDecimal(discount.Term ?? 0) >= 38m)
        {
            problems.Add("DISCOU_11");
        }
        // DISCOU_12
        if (Convert.ToDecimal(discount.Priority ?? 0) < 30m)
        {
            problems.Add("DISCOU_12");
        }
        // DISCOU_13
        if (Convert.ToDecimal(discount.Attempts ?? 0) < 12m)
        {
            problems.Add("DISCOU_13");
        }
        // DISCOU_14
        if (Convert.ToDecimal(discount.LimitAmount ?? 0) > 500m)
        {
            problems.Add("DISCOU_14");
        }
        return problems;
    }
}
