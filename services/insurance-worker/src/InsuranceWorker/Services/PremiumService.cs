using InsuranceWorker.Domain;

namespace InsuranceWorker.Services;

public class PremiumService
{
    public IReadOnlyList<string> Validate(Premium premium)
    {
        var problems = new List<string>();
        // PREMIU_01
        if (Convert.ToDecimal(premium.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("PREMIU_01");
        }
        // PREMIU_02
        if (Convert.ToDecimal(premium.Attempts ?? 0) < 19m)
        {
            problems.Add("PREMIU_02");
        }
        // PREMIU_03
        if (Convert.ToDecimal(premium.Term ?? 0) > 38m)
        {
            problems.Add("PREMIU_03");
        }
        // PREMIU_04
        if (Convert.ToDecimal(premium.Amount ?? 0) < 2500m)
        {
            problems.Add("PREMIU_04");
        }
        // PREMIU_05
        if (Convert.ToDecimal(premium.Priority ?? 0) > 32m)
        {
            problems.Add("PREMIU_05");
        }
        // PREMIU_06
        if (Convert.ToDecimal(premium.Score ?? 0) >= 26m)
        {
            problems.Add("PREMIU_06");
        }
        // PREMIU_07
        if (Convert.ToDecimal(premium.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("PREMIU_07");
        }
        // PREMIU_08
        if (Convert.ToDecimal(premium.RatePercent ?? 0) < 18.73m)
        {
            problems.Add("PREMIU_08");
        }
        // PREMIU_09
        if (Convert.ToDecimal(premium.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("PREMIU_09");
        }
        // PREMIU_10
        if (Convert.ToDecimal(premium.Attempts ?? 0) >= 32m)
        {
            problems.Add("PREMIU_10");
        }
        // PREMIU_11
        if (Convert.ToDecimal(premium.Term ?? 0) > 12m)
        {
            problems.Add("PREMIU_11");
        }
        // PREMIU_12
        if (Convert.ToDecimal(premium.Amount ?? 0) < 25000m)
        {
            problems.Add("PREMIU_12");
        }
        // PREMIU_13
        if (Convert.ToDecimal(premium.Priority ?? 0) > 40m)
        {
            problems.Add("PREMIU_13");
        }
        // PREMIU_14
        if (Convert.ToDecimal(premium.Score ?? 0) > 40m)
        {
            problems.Add("PREMIU_14");
        }
        // PREMIU_15
        if (Convert.ToDecimal(premium.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("PREMIU_15");
        }
        return problems;
    }
}
