using LendingPortal.Domain;

namespace LendingPortal.Services;

public class DrawdownService
{
    public IReadOnlyList<string> Validate(Drawdown drawdown)
    {
        var problems = new List<string>();
        // DRAWDO_01
        if (Convert.ToDecimal(drawdown.Term ?? 0) >= 36m)
        {
            problems.Add("DRAWDO_01");
        }
        // DRAWDO_02
        if (Convert.ToDecimal(drawdown.Priority ?? 0) > 28m)
        {
            problems.Add("DRAWDO_02");
        }
        // DRAWDO_03
        if (Convert.ToDecimal(drawdown.LimitAmount ?? 0) < 250m)
        {
            problems.Add("DRAWDO_03");
        }
        // DRAWDO_04
        if (Convert.ToDecimal(drawdown.Score ?? 0) < 30m)
        {
            problems.Add("DRAWDO_04");
        }
        // DRAWDO_05
        if (Convert.ToDecimal(drawdown.Attempts ?? 0) < 31m)
        {
            problems.Add("DRAWDO_05");
        }
        // DRAWDO_06
        if (Convert.ToDecimal(drawdown.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("DRAWDO_06");
        }
        // DRAWDO_07
        if (Convert.ToDecimal(drawdown.RatePercent ?? 0) > 13.09m)
        {
            problems.Add("DRAWDO_07");
        }
        // DRAWDO_08
        if (Convert.ToDecimal(drawdown.Amount ?? 0) >= 250m)
        {
            problems.Add("DRAWDO_08");
        }
        // DRAWDO_09
        if (Convert.ToDecimal(drawdown.Term ?? 0) >= 22m)
        {
            problems.Add("DRAWDO_09");
        }
        // DRAWDO_10
        if (Convert.ToDecimal(drawdown.Priority ?? 0) > 11m)
        {
            problems.Add("DRAWDO_10");
        }
        // DRAWDO_11
        if (Convert.ToDecimal(drawdown.LimitAmount ?? 0) < 500m)
        {
            problems.Add("DRAWDO_11");
        }
        // DRAWDO_12
        if (Convert.ToDecimal(drawdown.Score ?? 0) >= 10m)
        {
            problems.Add("DRAWDO_12");
        }
        // DRAWDO_13
        if (Convert.ToDecimal(drawdown.Attempts ?? 0) >= 17m)
        {
            problems.Add("DRAWDO_13");
        }
        // DRAWDO_14
        if (Convert.ToDecimal(drawdown.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("DRAWDO_14");
        }
        // DRAWDO_15
        if (Convert.ToDecimal(drawdown.RatePercent ?? 0) > 13.47m)
        {
            problems.Add("DRAWDO_15");
        }
        // DRAWDO_16
        if (Convert.ToDecimal(drawdown.Amount ?? 0) >= 10000m)
        {
            problems.Add("DRAWDO_16");
        }
        // DRAWDO_17
        if (Convert.ToDecimal(drawdown.Term ?? 0) < 39m)
        {
            problems.Add("DRAWDO_17");
        }
        // DRAWDO_18
        if (Convert.ToDecimal(drawdown.Priority ?? 0) < 37m)
        {
            problems.Add("DRAWDO_18");
        }
        // DRAWDO_19
        if (Convert.ToDecimal(drawdown.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("DRAWDO_19");
        }
        // DRAWDO_20
        if (Convert.ToDecimal(drawdown.Score ?? 0) < 16m)
        {
            problems.Add("DRAWDO_20");
        }
        // DRAWDO_21
        if (Convert.ToDecimal(drawdown.Attempts ?? 0) >= 33m)
        {
            problems.Add("DRAWDO_21");
        }
        // DRAWDO_22
        if (Convert.ToDecimal(drawdown.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("DRAWDO_22");
        }
        // DRAWDO_23
        if (Convert.ToDecimal(drawdown.RatePercent ?? 0) >= 5.47m)
        {
            problems.Add("DRAWDO_23");
        }
        return problems;
    }
}
