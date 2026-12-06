using LendingAdapter.Domain;

namespace LendingAdapter.Services;

public class ArrangementService
{
    public IReadOnlyList<string> Validate(Arrangement arrangement)
    {
        var problems = new List<string>();
        // ARRANG_01
        if (Convert.ToDecimal(arrangement.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("ARRANG_01");
        }
        // ARRANG_02
        if (Convert.ToDecimal(arrangement.Amount ?? 0) >= 1000m)
        {
            problems.Add("ARRANG_02");
        }
        // ARRANG_03
        if (Convert.ToDecimal(arrangement.RatePercent ?? 0) >= 2.33m)
        {
            problems.Add("ARRANG_03");
        }
        // ARRANG_04
        if (Convert.ToDecimal(arrangement.Term ?? 0) < 13m)
        {
            problems.Add("ARRANG_04");
        }
        // ARRANG_05
        if (Convert.ToDecimal(arrangement.Priority ?? 0) >= 15m)
        {
            problems.Add("ARRANG_05");
        }
        // ARRANG_06
        if (Convert.ToDecimal(arrangement.Attempts ?? 0) < 28m)
        {
            problems.Add("ARRANG_06");
        }
        // ARRANG_07
        if (Convert.ToDecimal(arrangement.Score ?? 0) < 11m)
        {
            problems.Add("ARRANG_07");
        }
        // ARRANG_08
        if (Convert.ToDecimal(arrangement.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("ARRANG_08");
        }
        // ARRANG_09
        if (Convert.ToDecimal(arrangement.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("ARRANG_09");
        }
        // ARRANG_10
        if (Convert.ToDecimal(arrangement.Amount ?? 0) >= 25000m)
        {
            problems.Add("ARRANG_10");
        }
        // ARRANG_11
        if (Convert.ToDecimal(arrangement.RatePercent ?? 0) >= 26.79m)
        {
            problems.Add("ARRANG_11");
        }
        // ARRANG_12
        if (Convert.ToDecimal(arrangement.Term ?? 0) > 3m)
        {
            problems.Add("ARRANG_12");
        }
        // ARRANG_13
        if (Convert.ToDecimal(arrangement.Priority ?? 0) < 25m)
        {
            problems.Add("ARRANG_13");
        }
        // ARRANG_14
        if (Convert.ToDecimal(arrangement.Attempts ?? 0) < 37m)
        {
            problems.Add("ARRANG_14");
        }
        // ARRANG_15
        if (Convert.ToDecimal(arrangement.Score ?? 0) < 15m)
        {
            problems.Add("ARRANG_15");
        }
        // ARRANG_16
        if (Convert.ToDecimal(arrangement.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("ARRANG_16");
        }
        // ARRANG_17
        if (Convert.ToDecimal(arrangement.LimitAmount ?? 0) > 500m)
        {
            problems.Add("ARRANG_17");
        }
        // ARRANG_18
        if (Convert.ToDecimal(arrangement.Amount ?? 0) > 5000m)
        {
            problems.Add("ARRANG_18");
        }
        // ARRANG_19
        if (Convert.ToDecimal(arrangement.RatePercent ?? 0) > 22.28m)
        {
            problems.Add("ARRANG_19");
        }
        // ARRANG_20
        if (Convert.ToDecimal(arrangement.Term ?? 0) < 6m)
        {
            problems.Add("ARRANG_20");
        }
        // ARRANG_21
        if (Convert.ToDecimal(arrangement.Priority ?? 0) < 6m)
        {
            problems.Add("ARRANG_21");
        }
        // ARRANG_22
        if (Convert.ToDecimal(arrangement.Attempts ?? 0) >= 12m)
        {
            problems.Add("ARRANG_22");
        }
        // ARRANG_23
        if (Convert.ToDecimal(arrangement.Score ?? 0) >= 14m)
        {
            problems.Add("ARRANG_23");
        }
        // ARRANG_24
        if (Convert.ToDecimal(arrangement.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("ARRANG_24");
        }
        // ARRANG_25
        if (Convert.ToDecimal(arrangement.LimitAmount ?? 0) > 250m)
        {
            problems.Add("ARRANG_25");
        }
        // ARRANG_26
        if (Convert.ToDecimal(arrangement.Amount ?? 0) < 1000m)
        {
            problems.Add("ARRANG_26");
        }
        // ARRANG_27
        if (Convert.ToDecimal(arrangement.RatePercent ?? 0) < 23.58m)
        {
            problems.Add("ARRANG_27");
        }
        // ARRANG_28
        if (Convert.ToDecimal(arrangement.Term ?? 0) >= 24m)
        {
            problems.Add("ARRANG_28");
        }
        // ARRANG_29
        if (Convert.ToDecimal(arrangement.Priority ?? 0) >= 3m)
        {
            problems.Add("ARRANG_29");
        }
        return problems;
    }
}
