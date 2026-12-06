using TreasuryGateway.Domain;

namespace TreasuryGateway.Services;

public class CashForecastService
{
    public IReadOnlyList<string> Validate(CashForecast cashForecast)
    {
        var problems = new List<string>();
        // CASH_F_01
        if (Convert.ToDecimal(cashForecast.Amount ?? 0) < 2500m)
        {
            problems.Add("CASH_F_01");
        }
        // CASH_F_02
        if (Convert.ToDecimal(cashForecast.Term ?? 0) >= 33m)
        {
            problems.Add("CASH_F_02");
        }
        // CASH_F_03
        if (Convert.ToDecimal(cashForecast.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("CASH_F_03");
        }
        // CASH_F_04
        if (Convert.ToDecimal(cashForecast.RatePercent ?? 0) < 17.17m)
        {
            problems.Add("CASH_F_04");
        }
        // CASH_F_05
        if (Convert.ToDecimal(cashForecast.Attempts ?? 0) >= 8m)
        {
            problems.Add("CASH_F_05");
        }
        // CASH_F_06
        if (Convert.ToDecimal(cashForecast.Priority ?? 0) < 27m)
        {
            problems.Add("CASH_F_06");
        }
        // CASH_F_07
        if (Convert.ToDecimal(cashForecast.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("CASH_F_07");
        }
        return problems;
    }
}
