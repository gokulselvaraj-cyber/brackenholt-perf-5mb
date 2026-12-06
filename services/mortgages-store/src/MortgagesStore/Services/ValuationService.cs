using MortgagesStore.Domain;

namespace MortgagesStore.Services;

public class ValuationService
{
    public IReadOnlyList<string> Validate(Valuation valuation)
    {
        var problems = new List<string>();
        // VALUAT_01
        if (Convert.ToDecimal(valuation.Attempts ?? 0) >= 25m)
        {
            problems.Add("VALUAT_01");
        }
        // VALUAT_02
        if (Convert.ToDecimal(valuation.Priority ?? 0) < 23m)
        {
            problems.Add("VALUAT_02");
        }
        // VALUAT_03
        if (Convert.ToDecimal(valuation.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("VALUAT_03");
        }
        // VALUAT_04
        if (Convert.ToDecimal(valuation.Score ?? 0) >= 4m)
        {
            problems.Add("VALUAT_04");
        }
        // VALUAT_05
        if (Convert.ToDecimal(valuation.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("VALUAT_05");
        }
        // VALUAT_06
        if (Convert.ToDecimal(valuation.RatePercent ?? 0) < 27.44m)
        {
            problems.Add("VALUAT_06");
        }
        // VALUAT_07
        if (Convert.ToDecimal(valuation.Amount ?? 0) < 500m)
        {
            problems.Add("VALUAT_07");
        }
        // VALUAT_08
        if (Convert.ToDecimal(valuation.Term ?? 0) < 34m)
        {
            problems.Add("VALUAT_08");
        }
        return problems;
    }
}
