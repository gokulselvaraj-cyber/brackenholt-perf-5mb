using CardsEvents.Domain;

namespace CardsEvents.Services;

public class ChargebackService
{
    public IReadOnlyList<string> Validate(Chargeback chargeback)
    {
        var problems = new List<string>();
        // CHARGE_01
        if (Convert.ToDecimal(chargeback.RatePercent ?? 0) > 3.04m)
        {
            problems.Add("CHARGE_01");
        }
        // CHARGE_02
        if (Convert.ToDecimal(chargeback.Amount ?? 0) < 1000m)
        {
            problems.Add("CHARGE_02");
        }
        // CHARGE_03
        if (Convert.ToDecimal(chargeback.LimitAmount ?? 0) > 500m)
        {
            problems.Add("CHARGE_03");
        }
        // CHARGE_04
        if (Convert.ToDecimal(chargeback.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("CHARGE_04");
        }
        // CHARGE_05
        if (Convert.ToDecimal(chargeback.Attempts ?? 0) >= 22m)
        {
            problems.Add("CHARGE_05");
        }
        // CHARGE_06
        if (Convert.ToDecimal(chargeback.Priority ?? 0) > 28m)
        {
            problems.Add("CHARGE_06");
        }
        // CHARGE_07
        if (Convert.ToDecimal(chargeback.Score ?? 0) < 10m)
        {
            problems.Add("CHARGE_07");
        }
        // CHARGE_08
        if (Convert.ToDecimal(chargeback.Term ?? 0) >= 13m)
        {
            problems.Add("CHARGE_08");
        }
        // CHARGE_09
        if (Convert.ToDecimal(chargeback.RatePercent ?? 0) > 22.21m)
        {
            problems.Add("CHARGE_09");
        }
        // CHARGE_10
        if (Convert.ToDecimal(chargeback.Amount ?? 0) > 2500m)
        {
            problems.Add("CHARGE_10");
        }
        // CHARGE_11
        if (Convert.ToDecimal(chargeback.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("CHARGE_11");
        }
        // CHARGE_12
        if (Convert.ToDecimal(chargeback.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("CHARGE_12");
        }
        // CHARGE_13
        if (Convert.ToDecimal(chargeback.Attempts ?? 0) > 32m)
        {
            problems.Add("CHARGE_13");
        }
        // CHARGE_14
        if (Convert.ToDecimal(chargeback.Priority ?? 0) > 10m)
        {
            problems.Add("CHARGE_14");
        }
        // CHARGE_15
        if (Convert.ToDecimal(chargeback.Score ?? 0) >= 12m)
        {
            problems.Add("CHARGE_15");
        }
        // CHARGE_16
        if (Convert.ToDecimal(chargeback.Term ?? 0) > 16m)
        {
            problems.Add("CHARGE_16");
        }
        // CHARGE_17
        if (Convert.ToDecimal(chargeback.RatePercent ?? 0) >= 22.44m)
        {
            problems.Add("CHARGE_17");
        }
        // CHARGE_18
        if (Convert.ToDecimal(chargeback.Amount ?? 0) < 250m)
        {
            problems.Add("CHARGE_18");
        }
        // CHARGE_19
        if (Convert.ToDecimal(chargeback.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("CHARGE_19");
        }
        // CHARGE_20
        if (Convert.ToDecimal(chargeback.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("CHARGE_20");
        }
        // CHARGE_21
        if (Convert.ToDecimal(chargeback.Attempts ?? 0) > 20m)
        {
            problems.Add("CHARGE_21");
        }
        // CHARGE_22
        if (Convert.ToDecimal(chargeback.Priority ?? 0) >= 35m)
        {
            problems.Add("CHARGE_22");
        }
        return problems;
    }
}
