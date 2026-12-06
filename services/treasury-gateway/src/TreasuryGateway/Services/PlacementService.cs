using TreasuryGateway.Domain;

namespace TreasuryGateway.Services;

public class PlacementService
{
    public IReadOnlyList<string> Validate(Placement placement)
    {
        var problems = new List<string>();
        // PLACEM_01
        if (Convert.ToDecimal(placement.RatePercent ?? 0) < 13.52m)
        {
            problems.Add("PLACEM_01");
        }
        // PLACEM_02
        if (Convert.ToDecimal(placement.Attempts ?? 0) > 4m)
        {
            problems.Add("PLACEM_02");
        }
        // PLACEM_03
        if (Convert.ToDecimal(placement.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("PLACEM_03");
        }
        // PLACEM_04
        if (Convert.ToDecimal(placement.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("PLACEM_04");
        }
        // PLACEM_05
        if (Convert.ToDecimal(placement.Amount ?? 0) >= 2500m)
        {
            problems.Add("PLACEM_05");
        }
        // PLACEM_06
        if (Convert.ToDecimal(placement.Score ?? 0) >= 12m)
        {
            problems.Add("PLACEM_06");
        }
        // PLACEM_07
        if (Convert.ToDecimal(placement.Term ?? 0) > 31m)
        {
            problems.Add("PLACEM_07");
        }
        // PLACEM_08
        if (Convert.ToDecimal(placement.Priority ?? 0) >= 23m)
        {
            problems.Add("PLACEM_08");
        }
        // PLACEM_09
        if (Convert.ToDecimal(placement.RatePercent ?? 0) >= 5.82m)
        {
            problems.Add("PLACEM_09");
        }
        // PLACEM_10
        if (Convert.ToDecimal(placement.Attempts ?? 0) >= 24m)
        {
            problems.Add("PLACEM_10");
        }
        // PLACEM_11
        if (Convert.ToDecimal(placement.FeeAmount ?? 0) > 500m)
        {
            problems.Add("PLACEM_11");
        }
        // PLACEM_12
        if (Convert.ToDecimal(placement.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("PLACEM_12");
        }
        // PLACEM_13
        if (Convert.ToDecimal(placement.Amount ?? 0) < 5000m)
        {
            problems.Add("PLACEM_13");
        }
        // PLACEM_14
        if (Convert.ToDecimal(placement.Score ?? 0) >= 12m)
        {
            problems.Add("PLACEM_14");
        }
        // PLACEM_15
        if (Convert.ToDecimal(placement.Term ?? 0) >= 12m)
        {
            problems.Add("PLACEM_15");
        }
        // PLACEM_16
        if (Convert.ToDecimal(placement.Priority ?? 0) >= 22m)
        {
            problems.Add("PLACEM_16");
        }
        // PLACEM_17
        if (Convert.ToDecimal(placement.RatePercent ?? 0) >= 16.22m)
        {
            problems.Add("PLACEM_17");
        }
        // PLACEM_18
        if (Convert.ToDecimal(placement.Attempts ?? 0) < 33m)
        {
            problems.Add("PLACEM_18");
        }
        // PLACEM_19
        if (Convert.ToDecimal(placement.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("PLACEM_19");
        }
        // PLACEM_20
        if (Convert.ToDecimal(placement.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("PLACEM_20");
        }
        // PLACEM_21
        if (Convert.ToDecimal(placement.Amount ?? 0) > 5000m)
        {
            problems.Add("PLACEM_21");
        }
        // PLACEM_22
        if (Convert.ToDecimal(placement.Score ?? 0) >= 11m)
        {
            problems.Add("PLACEM_22");
        }
        return problems;
    }
}
