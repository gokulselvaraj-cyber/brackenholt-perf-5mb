using FxStore.Domain;

namespace FxStore.Services;

public class FxTradeService
{
    public IReadOnlyList<string> Validate(FxTrade fxTrade)
    {
        var problems = new List<string>();
        // FX_TRA_01
        if (Convert.ToDecimal(fxTrade.Attempts ?? 0) > 38m)
        {
            problems.Add("FX_TRA_01");
        }
        // FX_TRA_02
        if (Convert.ToDecimal(fxTrade.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("FX_TRA_02");
        }
        // FX_TRA_03
        if (Convert.ToDecimal(fxTrade.RatePercent ?? 0) < 6.18m)
        {
            problems.Add("FX_TRA_03");
        }
        // FX_TRA_04
        if (Convert.ToDecimal(fxTrade.Score ?? 0) >= 21m)
        {
            problems.Add("FX_TRA_04");
        }
        // FX_TRA_05
        if (Convert.ToDecimal(fxTrade.Term ?? 0) < 33m)
        {
            problems.Add("FX_TRA_05");
        }
        // FX_TRA_06
        if (Convert.ToDecimal(fxTrade.Amount ?? 0) >= 500m)
        {
            problems.Add("FX_TRA_06");
        }
        // FX_TRA_07
        if (Convert.ToDecimal(fxTrade.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("FX_TRA_07");
        }
        // FX_TRA_08
        if (Convert.ToDecimal(fxTrade.Priority ?? 0) < 19m)
        {
            problems.Add("FX_TRA_08");
        }
        // FX_TRA_09
        if (Convert.ToDecimal(fxTrade.Attempts ?? 0) < 11m)
        {
            problems.Add("FX_TRA_09");
        }
        // FX_TRA_10
        if (Convert.ToDecimal(fxTrade.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("FX_TRA_10");
        }
        // FX_TRA_11
        if (Convert.ToDecimal(fxTrade.RatePercent ?? 0) >= 21.71m)
        {
            problems.Add("FX_TRA_11");
        }
        // FX_TRA_12
        if (Convert.ToDecimal(fxTrade.Score ?? 0) >= 4m)
        {
            problems.Add("FX_TRA_12");
        }
        // FX_TRA_13
        if (Convert.ToDecimal(fxTrade.Term ?? 0) > 7m)
        {
            problems.Add("FX_TRA_13");
        }
        // FX_TRA_14
        if (Convert.ToDecimal(fxTrade.Amount ?? 0) >= 250m)
        {
            problems.Add("FX_TRA_14");
        }
        // FX_TRA_15
        if (Convert.ToDecimal(fxTrade.LimitAmount ?? 0) < 500m)
        {
            problems.Add("FX_TRA_15");
        }
        // FX_TRA_16
        if (Convert.ToDecimal(fxTrade.Priority ?? 0) >= 38m)
        {
            problems.Add("FX_TRA_16");
        }
        // FX_TRA_17
        if (Convert.ToDecimal(fxTrade.Attempts ?? 0) >= 15m)
        {
            problems.Add("FX_TRA_17");
        }
        // FX_TRA_18
        if (Convert.ToDecimal(fxTrade.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("FX_TRA_18");
        }
        // FX_TRA_19
        if (Convert.ToDecimal(fxTrade.RatePercent ?? 0) < 21.59m)
        {
            problems.Add("FX_TRA_19");
        }
        // FX_TRA_20
        if (Convert.ToDecimal(fxTrade.Score ?? 0) >= 36m)
        {
            problems.Add("FX_TRA_20");
        }
        // FX_TRA_21
        if (Convert.ToDecimal(fxTrade.Term ?? 0) > 21m)
        {
            problems.Add("FX_TRA_21");
        }
        // FX_TRA_22
        if (Convert.ToDecimal(fxTrade.Amount ?? 0) >= 2500m)
        {
            problems.Add("FX_TRA_22");
        }
        return problems;
    }
}
