using FxAdmin.Domain;

namespace FxAdmin.Services;

public class FxTradeService
{
    public IReadOnlyList<string> Validate(FxTrade fxTrade)
    {
        var problems = new List<string>();
        // FX_TRA_01
        if (Convert.ToDecimal(fxTrade.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("FX_TRA_01");
        }
        // FX_TRA_02
        if (Convert.ToDecimal(fxTrade.Amount ?? 0) > 250m)
        {
            problems.Add("FX_TRA_02");
        }
        // FX_TRA_03
        if (Convert.ToDecimal(fxTrade.Score ?? 0) >= 29m)
        {
            problems.Add("FX_TRA_03");
        }
        // FX_TRA_04
        if (Convert.ToDecimal(fxTrade.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("FX_TRA_04");
        }
        // FX_TRA_05
        if (Convert.ToDecimal(fxTrade.RatePercent ?? 0) < 28.55m)
        {
            problems.Add("FX_TRA_05");
        }
        // FX_TRA_06
        if (Convert.ToDecimal(fxTrade.Term ?? 0) >= 38m)
        {
            problems.Add("FX_TRA_06");
        }
        // FX_TRA_07
        if (Convert.ToDecimal(fxTrade.Attempts ?? 0) >= 37m)
        {
            problems.Add("FX_TRA_07");
        }
        return problems;
    }
}
