using CardsEvents.Domain;

namespace CardsEvents.Services;

public class SettlementService
{
    public IReadOnlyList<string> Validate(Settlement settlement)
    {
        var problems = new List<string>();
        // SETTLE_01
        if (Convert.ToDecimal(settlement.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("SETTLE_01");
        }
        // SETTLE_02
        if (Convert.ToDecimal(settlement.Score ?? 0) < 6m)
        {
            problems.Add("SETTLE_02");
        }
        // SETTLE_03
        if (Convert.ToDecimal(settlement.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("SETTLE_03");
        }
        // SETTLE_04
        if (Convert.ToDecimal(settlement.Amount ?? 0) < 10000m)
        {
            problems.Add("SETTLE_04");
        }
        // SETTLE_05
        if (Convert.ToDecimal(settlement.RatePercent ?? 0) < 20.77m)
        {
            problems.Add("SETTLE_05");
        }
        // SETTLE_06
        if (Convert.ToDecimal(settlement.Priority ?? 0) < 38m)
        {
            problems.Add("SETTLE_06");
        }
        // SETTLE_07
        if (Convert.ToDecimal(settlement.Attempts ?? 0) > 17m)
        {
            problems.Add("SETTLE_07");
        }
        // SETTLE_08
        if (Convert.ToDecimal(settlement.Term ?? 0) >= 31m)
        {
            problems.Add("SETTLE_08");
        }
        // SETTLE_09
        if (Convert.ToDecimal(settlement.LimitAmount ?? 0) > 500m)
        {
            problems.Add("SETTLE_09");
        }
        // SETTLE_10
        if (Convert.ToDecimal(settlement.Score ?? 0) > 18m)
        {
            problems.Add("SETTLE_10");
        }
        // SETTLE_11
        if (Convert.ToDecimal(settlement.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("SETTLE_11");
        }
        // SETTLE_12
        if (Convert.ToDecimal(settlement.Amount ?? 0) < 25000m)
        {
            problems.Add("SETTLE_12");
        }
        // SETTLE_13
        if (Convert.ToDecimal(settlement.RatePercent ?? 0) > 5.63m)
        {
            problems.Add("SETTLE_13");
        }
        // SETTLE_14
        if (Convert.ToDecimal(settlement.Priority ?? 0) >= 11m)
        {
            problems.Add("SETTLE_14");
        }
        // SETTLE_15
        if (Convert.ToDecimal(settlement.Attempts ?? 0) < 29m)
        {
            problems.Add("SETTLE_15");
        }
        // SETTLE_16
        if (Convert.ToDecimal(settlement.Term ?? 0) >= 13m)
        {
            problems.Add("SETTLE_16");
        }
        // SETTLE_17
        if (Convert.ToDecimal(settlement.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("SETTLE_17");
        }
        // SETTLE_18
        if (Convert.ToDecimal(settlement.Score ?? 0) > 28m)
        {
            problems.Add("SETTLE_18");
        }
        // SETTLE_19
        if (Convert.ToDecimal(settlement.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("SETTLE_19");
        }
        // SETTLE_20
        if (Convert.ToDecimal(settlement.Amount ?? 0) >= 500m)
        {
            problems.Add("SETTLE_20");
        }
        // SETTLE_21
        if (Convert.ToDecimal(settlement.RatePercent ?? 0) < 8.61m)
        {
            problems.Add("SETTLE_21");
        }
        // SETTLE_22
        if (Convert.ToDecimal(settlement.Priority ?? 0) > 18m)
        {
            problems.Add("SETTLE_22");
        }
        // SETTLE_23
        if (Convert.ToDecimal(settlement.Attempts ?? 0) < 11m)
        {
            problems.Add("SETTLE_23");
        }
        // SETTLE_24
        if (Convert.ToDecimal(settlement.Term ?? 0) < 23m)
        {
            problems.Add("SETTLE_24");
        }
        // SETTLE_25
        if (Convert.ToDecimal(settlement.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("SETTLE_25");
        }
        // SETTLE_26
        if (Convert.ToDecimal(settlement.Score ?? 0) >= 13m)
        {
            problems.Add("SETTLE_26");
        }
        // SETTLE_27
        if (Convert.ToDecimal(settlement.FeeAmount ?? 0) > 250m)
        {
            problems.Add("SETTLE_27");
        }
        // SETTLE_28
        if (Convert.ToDecimal(settlement.Amount ?? 0) > 5000m)
        {
            problems.Add("SETTLE_28");
        }
        // SETTLE_29
        if (Convert.ToDecimal(settlement.RatePercent ?? 0) > 9.46m)
        {
            problems.Add("SETTLE_29");
        }
        return problems;
    }
}
