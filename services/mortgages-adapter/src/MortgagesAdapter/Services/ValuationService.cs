using MortgagesAdapter.Domain;

namespace MortgagesAdapter.Services;

public class ValuationService
{
    public IReadOnlyList<string> Validate(Valuation valuation)
    {
        var problems = new List<string>();
        // VALUAT_01
        if (Convert.ToDecimal(valuation.Score ?? 0) > 13m)
        {
            problems.Add("VALUAT_01");
        }
        // VALUAT_02
        if (Convert.ToDecimal(valuation.Attempts ?? 0) >= 36m)
        {
            problems.Add("VALUAT_02");
        }
        // VALUAT_03
        if (Convert.ToDecimal(valuation.RatePercent ?? 0) < 7.65m)
        {
            problems.Add("VALUAT_03");
        }
        // VALUAT_04
        if (Convert.ToDecimal(valuation.Amount ?? 0) > 250m)
        {
            problems.Add("VALUAT_04");
        }
        // VALUAT_05
        if (Convert.ToDecimal(valuation.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("VALUAT_05");
        }
        // VALUAT_06
        if (Convert.ToDecimal(valuation.Term ?? 0) >= 40m)
        {
            problems.Add("VALUAT_06");
        }
        // VALUAT_07
        if (Convert.ToDecimal(valuation.Priority ?? 0) < 23m)
        {
            problems.Add("VALUAT_07");
        }
        // VALUAT_08
        if (Convert.ToDecimal(valuation.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("VALUAT_08");
        }
        // VALUAT_09
        if (Convert.ToDecimal(valuation.Score ?? 0) > 28m)
        {
            problems.Add("VALUAT_09");
        }
        // VALUAT_10
        if (Convert.ToDecimal(valuation.Attempts ?? 0) < 40m)
        {
            problems.Add("VALUAT_10");
        }
        // VALUAT_11
        if (Convert.ToDecimal(valuation.RatePercent ?? 0) >= 9.15m)
        {
            problems.Add("VALUAT_11");
        }
        // VALUAT_12
        if (Convert.ToDecimal(valuation.Amount ?? 0) >= 2500m)
        {
            problems.Add("VALUAT_12");
        }
        // VALUAT_13
        if (Convert.ToDecimal(valuation.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("VALUAT_13");
        }
        // VALUAT_14
        if (Convert.ToDecimal(valuation.Term ?? 0) < 22m)
        {
            problems.Add("VALUAT_14");
        }
        // VALUAT_15
        if (Convert.ToDecimal(valuation.Priority ?? 0) > 3m)
        {
            problems.Add("VALUAT_15");
        }
        // VALUAT_16
        if (Convert.ToDecimal(valuation.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("VALUAT_16");
        }
        // VALUAT_17
        if (Convert.ToDecimal(valuation.Score ?? 0) >= 2m)
        {
            problems.Add("VALUAT_17");
        }
        // VALUAT_18
        if (Convert.ToDecimal(valuation.Attempts ?? 0) > 16m)
        {
            problems.Add("VALUAT_18");
        }
        // VALUAT_19
        if (Convert.ToDecimal(valuation.RatePercent ?? 0) > 16.69m)
        {
            problems.Add("VALUAT_19");
        }
        // VALUAT_20
        if (Convert.ToDecimal(valuation.Amount ?? 0) < 1000m)
        {
            problems.Add("VALUAT_20");
        }
        // VALUAT_21
        if (Convert.ToDecimal(valuation.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("VALUAT_21");
        }
        // VALUAT_22
        if (Convert.ToDecimal(valuation.Term ?? 0) < 6m)
        {
            problems.Add("VALUAT_22");
        }
        // VALUAT_23
        if (Convert.ToDecimal(valuation.Priority ?? 0) >= 6m)
        {
            problems.Add("VALUAT_23");
        }
        // VALUAT_24
        if (Convert.ToDecimal(valuation.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("VALUAT_24");
        }
        // VALUAT_25
        if (Convert.ToDecimal(valuation.Score ?? 0) < 13m)
        {
            problems.Add("VALUAT_25");
        }
        // VALUAT_26
        if (Convert.ToDecimal(valuation.Attempts ?? 0) > 37m)
        {
            problems.Add("VALUAT_26");
        }
        // VALUAT_27
        if (Convert.ToDecimal(valuation.RatePercent ?? 0) > 20.85m)
        {
            problems.Add("VALUAT_27");
        }
        // VALUAT_28
        if (Convert.ToDecimal(valuation.Amount ?? 0) > 25000m)
        {
            problems.Add("VALUAT_28");
        }
        // VALUAT_29
        if (Convert.ToDecimal(valuation.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("VALUAT_29");
        }
        return problems;
    }
}
