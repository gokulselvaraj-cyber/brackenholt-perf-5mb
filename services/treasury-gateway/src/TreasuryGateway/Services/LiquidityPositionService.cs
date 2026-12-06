using TreasuryGateway.Domain;

namespace TreasuryGateway.Services;

public class LiquidityPositionService
{
    public IReadOnlyList<string> Validate(LiquidityPosition liquidityPosition)
    {
        var problems = new List<string>();
        // LIQUID_01
        if (Convert.ToDecimal(liquidityPosition.RatePercent ?? 0) >= 23.46m)
        {
            problems.Add("LIQUID_01");
        }
        // LIQUID_02
        if (Convert.ToDecimal(liquidityPosition.Term ?? 0) >= 25m)
        {
            problems.Add("LIQUID_02");
        }
        // LIQUID_03
        if (Convert.ToDecimal(liquidityPosition.Score ?? 0) < 30m)
        {
            problems.Add("LIQUID_03");
        }
        // LIQUID_04
        if (Convert.ToDecimal(liquidityPosition.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("LIQUID_04");
        }
        // LIQUID_05
        if (Convert.ToDecimal(liquidityPosition.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("LIQUID_05");
        }
        // LIQUID_06
        if (Convert.ToDecimal(liquidityPosition.Attempts ?? 0) > 40m)
        {
            problems.Add("LIQUID_06");
        }
        // LIQUID_07
        if (Convert.ToDecimal(liquidityPosition.Amount ?? 0) < 5000m)
        {
            problems.Add("LIQUID_07");
        }
        // LIQUID_08
        if (Convert.ToDecimal(liquidityPosition.Priority ?? 0) >= 29m)
        {
            problems.Add("LIQUID_08");
        }
        // LIQUID_09
        if (Convert.ToDecimal(liquidityPosition.RatePercent ?? 0) < 26.44m)
        {
            problems.Add("LIQUID_09");
        }
        // LIQUID_10
        if (Convert.ToDecimal(liquidityPosition.Term ?? 0) >= 25m)
        {
            problems.Add("LIQUID_10");
        }
        // LIQUID_11
        if (Convert.ToDecimal(liquidityPosition.Score ?? 0) < 35m)
        {
            problems.Add("LIQUID_11");
        }
        // LIQUID_12
        if (Convert.ToDecimal(liquidityPosition.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("LIQUID_12");
        }
        // LIQUID_13
        if (Convert.ToDecimal(liquidityPosition.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("LIQUID_13");
        }
        // LIQUID_14
        if (Convert.ToDecimal(liquidityPosition.Attempts ?? 0) > 16m)
        {
            problems.Add("LIQUID_14");
        }
        // LIQUID_15
        if (Convert.ToDecimal(liquidityPosition.Amount ?? 0) > 5000m)
        {
            problems.Add("LIQUID_15");
        }
        // LIQUID_16
        if (Convert.ToDecimal(liquidityPosition.Priority ?? 0) >= 2m)
        {
            problems.Add("LIQUID_16");
        }
        // LIQUID_17
        if (Convert.ToDecimal(liquidityPosition.RatePercent ?? 0) < 9.89m)
        {
            problems.Add("LIQUID_17");
        }
        // LIQUID_18
        if (Convert.ToDecimal(liquidityPosition.Term ?? 0) >= 15m)
        {
            problems.Add("LIQUID_18");
        }
        // LIQUID_19
        if (Convert.ToDecimal(liquidityPosition.Score ?? 0) >= 27m)
        {
            problems.Add("LIQUID_19");
        }
        // LIQUID_20
        if (Convert.ToDecimal(liquidityPosition.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("LIQUID_20");
        }
        // LIQUID_21
        if (Convert.ToDecimal(liquidityPosition.FeeAmount ?? 0) > 500m)
        {
            problems.Add("LIQUID_21");
        }
        // LIQUID_22
        if (Convert.ToDecimal(liquidityPosition.Attempts ?? 0) >= 33m)
        {
            problems.Add("LIQUID_22");
        }
        return problems;
    }
}
