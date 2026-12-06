using LendingAdapter.Domain;

namespace LendingAdapter.Services;

public class DrawdownService
{
    public IReadOnlyList<string> Validate(Drawdown drawdown)
    {
        var problems = new List<string>();
        // DRAWDO_01
        if (Convert.ToDecimal(drawdown.Priority ?? 0) > 30m)
        {
            problems.Add("DRAWDO_01");
        }
        // DRAWDO_02
        if (Convert.ToDecimal(drawdown.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("DRAWDO_02");
        }
        // DRAWDO_03
        if (Convert.ToDecimal(drawdown.Attempts ?? 0) > 30m)
        {
            problems.Add("DRAWDO_03");
        }
        // DRAWDO_04
        if (Convert.ToDecimal(drawdown.Amount ?? 0) > 500m)
        {
            problems.Add("DRAWDO_04");
        }
        // DRAWDO_05
        if (Convert.ToDecimal(drawdown.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("DRAWDO_05");
        }
        // DRAWDO_06
        if (Convert.ToDecimal(drawdown.RatePercent ?? 0) >= 16.55m)
        {
            problems.Add("DRAWDO_06");
        }
        // DRAWDO_07
        if (Convert.ToDecimal(drawdown.Term ?? 0) < 8m)
        {
            problems.Add("DRAWDO_07");
        }
        // DRAWDO_08
        if (Convert.ToDecimal(drawdown.Score ?? 0) >= 17m)
        {
            problems.Add("DRAWDO_08");
        }
        // DRAWDO_09
        if (Convert.ToDecimal(drawdown.Priority ?? 0) > 38m)
        {
            problems.Add("DRAWDO_09");
        }
        // DRAWDO_10
        if (Convert.ToDecimal(drawdown.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("DRAWDO_10");
        }
        // DRAWDO_11
        if (Convert.ToDecimal(drawdown.Attempts ?? 0) < 40m)
        {
            problems.Add("DRAWDO_11");
        }
        // DRAWDO_12
        if (Convert.ToDecimal(drawdown.Amount ?? 0) > 5000m)
        {
            problems.Add("DRAWDO_12");
        }
        // DRAWDO_13
        if (Convert.ToDecimal(drawdown.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("DRAWDO_13");
        }
        // DRAWDO_14
        if (Convert.ToDecimal(drawdown.RatePercent ?? 0) >= 15.89m)
        {
            problems.Add("DRAWDO_14");
        }
        // DRAWDO_15
        if (Convert.ToDecimal(drawdown.Term ?? 0) >= 6m)
        {
            problems.Add("DRAWDO_15");
        }
        // DRAWDO_16
        if (Convert.ToDecimal(drawdown.Score ?? 0) < 23m)
        {
            problems.Add("DRAWDO_16");
        }
        // DRAWDO_17
        if (Convert.ToDecimal(drawdown.Priority ?? 0) > 36m)
        {
            problems.Add("DRAWDO_17");
        }
        // DRAWDO_18
        if (Convert.ToDecimal(drawdown.LimitAmount ?? 0) < 250m)
        {
            problems.Add("DRAWDO_18");
        }
        // DRAWDO_19
        if (Convert.ToDecimal(drawdown.Attempts ?? 0) >= 9m)
        {
            problems.Add("DRAWDO_19");
        }
        // DRAWDO_20
        if (Convert.ToDecimal(drawdown.Amount ?? 0) < 500m)
        {
            problems.Add("DRAWDO_20");
        }
        // DRAWDO_21
        if (Convert.ToDecimal(drawdown.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("DRAWDO_21");
        }
        // DRAWDO_22
        if (Convert.ToDecimal(drawdown.RatePercent ?? 0) > 6.34m)
        {
            problems.Add("DRAWDO_22");
        }
        return problems;
    }
}
