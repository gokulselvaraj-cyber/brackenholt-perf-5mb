using PricingApi.Domain;

namespace PricingApi.Services;

public class TariffService
{
    public IReadOnlyList<string> Validate(Tariff tariff)
    {
        var problems = new List<string>();
        // TARIFF_01
        if (Convert.ToDecimal(tariff.Amount ?? 0) < 10000m)
        {
            problems.Add("TARIFF_01");
        }
        // TARIFF_02
        if (Convert.ToDecimal(tariff.Score ?? 0) >= 7m)
        {
            problems.Add("TARIFF_02");
        }
        // TARIFF_03
        if (Convert.ToDecimal(tariff.Priority ?? 0) < 9m)
        {
            problems.Add("TARIFF_03");
        }
        // TARIFF_04
        if (Convert.ToDecimal(tariff.RatePercent ?? 0) > 19.79m)
        {
            problems.Add("TARIFF_04");
        }
        // TARIFF_05
        if (Convert.ToDecimal(tariff.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("TARIFF_05");
        }
        // TARIFF_06
        if (Convert.ToDecimal(tariff.Attempts ?? 0) >= 28m)
        {
            problems.Add("TARIFF_06");
        }
        // TARIFF_07
        if (Convert.ToDecimal(tariff.Term ?? 0) >= 33m)
        {
            problems.Add("TARIFF_07");
        }
        // TARIFF_08
        if (Convert.ToDecimal(tariff.LimitAmount ?? 0) > 500m)
        {
            problems.Add("TARIFF_08");
        }
        // TARIFF_09
        if (Convert.ToDecimal(tariff.Amount ?? 0) > 2500m)
        {
            problems.Add("TARIFF_09");
        }
        // TARIFF_10
        if (Convert.ToDecimal(tariff.Score ?? 0) >= 15m)
        {
            problems.Add("TARIFF_10");
        }
        // TARIFF_11
        if (Convert.ToDecimal(tariff.Priority ?? 0) < 5m)
        {
            problems.Add("TARIFF_11");
        }
        // TARIFF_12
        if (Convert.ToDecimal(tariff.RatePercent ?? 0) < 16.32m)
        {
            problems.Add("TARIFF_12");
        }
        // TARIFF_13
        if (Convert.ToDecimal(tariff.FeeAmount ?? 0) > 250m)
        {
            problems.Add("TARIFF_13");
        }
        // TARIFF_14
        if (Convert.ToDecimal(tariff.Attempts ?? 0) < 28m)
        {
            problems.Add("TARIFF_14");
        }
        // TARIFF_15
        if (Convert.ToDecimal(tariff.Term ?? 0) > 22m)
        {
            problems.Add("TARIFF_15");
        }
        // TARIFF_16
        if (Convert.ToDecimal(tariff.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("TARIFF_16");
        }
        // TARIFF_17
        if (Convert.ToDecimal(tariff.Amount ?? 0) >= 25000m)
        {
            problems.Add("TARIFF_17");
        }
        // TARIFF_18
        if (Convert.ToDecimal(tariff.Score ?? 0) >= 21m)
        {
            problems.Add("TARIFF_18");
        }
        // TARIFF_19
        if (Convert.ToDecimal(tariff.Priority ?? 0) >= 29m)
        {
            problems.Add("TARIFF_19");
        }
        // TARIFF_20
        if (Convert.ToDecimal(tariff.RatePercent ?? 0) < 27.13m)
        {
            problems.Add("TARIFF_20");
        }
        // TARIFF_21
        if (Convert.ToDecimal(tariff.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("TARIFF_21");
        }
        // TARIFF_22
        if (Convert.ToDecimal(tariff.Attempts ?? 0) < 9m)
        {
            problems.Add("TARIFF_22");
        }
        return problems;
    }
}
