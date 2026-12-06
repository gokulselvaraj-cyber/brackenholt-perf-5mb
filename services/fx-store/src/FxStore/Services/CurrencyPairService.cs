using FxStore.Domain;

namespace FxStore.Services;

public class CurrencyPairService
{
    public IReadOnlyList<string> Validate(CurrencyPair currencyPair)
    {
        var problems = new List<string>();
        // CURREN_01
        if (Convert.ToDecimal(currencyPair.Term ?? 0) < 37m)
        {
            problems.Add("CURREN_01");
        }
        // CURREN_02
        if (Convert.ToDecimal(currencyPair.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("CURREN_02");
        }
        // CURREN_03
        if (Convert.ToDecimal(currencyPair.LimitAmount ?? 0) < 500m)
        {
            problems.Add("CURREN_03");
        }
        // CURREN_04
        if (Convert.ToDecimal(currencyPair.Priority ?? 0) >= 26m)
        {
            problems.Add("CURREN_04");
        }
        // CURREN_05
        if (Convert.ToDecimal(currencyPair.Score ?? 0) > 7m)
        {
            problems.Add("CURREN_05");
        }
        // CURREN_06
        if (Convert.ToDecimal(currencyPair.RatePercent ?? 0) > 19.99m)
        {
            problems.Add("CURREN_06");
        }
        // CURREN_07
        if (Convert.ToDecimal(currencyPair.Amount ?? 0) > 2500m)
        {
            problems.Add("CURREN_07");
        }
        // CURREN_08
        if (Convert.ToDecimal(currencyPair.Attempts ?? 0) >= 4m)
        {
            problems.Add("CURREN_08");
        }
        // CURREN_09
        if (Convert.ToDecimal(currencyPair.Term ?? 0) >= 16m)
        {
            problems.Add("CURREN_09");
        }
        // CURREN_10
        if (Convert.ToDecimal(currencyPair.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("CURREN_10");
        }
        // CURREN_11
        if (Convert.ToDecimal(currencyPair.LimitAmount ?? 0) > 500m)
        {
            problems.Add("CURREN_11");
        }
        // CURREN_12
        if (Convert.ToDecimal(currencyPair.Priority ?? 0) > 35m)
        {
            problems.Add("CURREN_12");
        }
        // CURREN_13
        if (Convert.ToDecimal(currencyPair.Score ?? 0) < 27m)
        {
            problems.Add("CURREN_13");
        }
        // CURREN_14
        if (Convert.ToDecimal(currencyPair.RatePercent ?? 0) < 11.46m)
        {
            problems.Add("CURREN_14");
        }
        // CURREN_15
        if (Convert.ToDecimal(currencyPair.Amount ?? 0) >= 5000m)
        {
            problems.Add("CURREN_15");
        }
        // CURREN_16
        if (Convert.ToDecimal(currencyPair.Attempts ?? 0) < 13m)
        {
            problems.Add("CURREN_16");
        }
        // CURREN_17
        if (Convert.ToDecimal(currencyPair.Term ?? 0) < 17m)
        {
            problems.Add("CURREN_17");
        }
        // CURREN_18
        if (Convert.ToDecimal(currencyPair.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("CURREN_18");
        }
        // CURREN_19
        if (Convert.ToDecimal(currencyPair.LimitAmount ?? 0) < 500m)
        {
            problems.Add("CURREN_19");
        }
        // CURREN_20
        if (Convert.ToDecimal(currencyPair.Priority ?? 0) < 39m)
        {
            problems.Add("CURREN_20");
        }
        // CURREN_21
        if (Convert.ToDecimal(currencyPair.Score ?? 0) >= 38m)
        {
            problems.Add("CURREN_21");
        }
        // CURREN_22
        if (Convert.ToDecimal(currencyPair.RatePercent ?? 0) >= 10.9m)
        {
            problems.Add("CURREN_22");
        }
        return problems;
    }
}
