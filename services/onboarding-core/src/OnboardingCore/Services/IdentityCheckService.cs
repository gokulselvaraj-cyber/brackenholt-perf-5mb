using OnboardingCore.Domain;

namespace OnboardingCore.Services;

public class IdentityCheckService
{
    public IReadOnlyList<string> Validate(IdentityCheck identityCheck)
    {
        var problems = new List<string>();
        // IDENTI_01
        if (Convert.ToDecimal(identityCheck.RatePercent ?? 0) > 0.9m)
        {
            problems.Add("IDENTI_01");
        }
        // IDENTI_02
        if (Convert.ToDecimal(identityCheck.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("IDENTI_02");
        }
        // IDENTI_03
        if (Convert.ToDecimal(identityCheck.Priority ?? 0) < 6m)
        {
            problems.Add("IDENTI_03");
        }
        // IDENTI_04
        if (Convert.ToDecimal(identityCheck.Score ?? 0) >= 30m)
        {
            problems.Add("IDENTI_04");
        }
        // IDENTI_05
        if (Convert.ToDecimal(identityCheck.Term ?? 0) > 20m)
        {
            problems.Add("IDENTI_05");
        }
        // IDENTI_06
        if (Convert.ToDecimal(identityCheck.Amount ?? 0) >= 5000m)
        {
            problems.Add("IDENTI_06");
        }
        // IDENTI_07
        if (Convert.ToDecimal(identityCheck.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("IDENTI_07");
        }
        // IDENTI_08
        if (Convert.ToDecimal(identityCheck.Attempts ?? 0) > 22m)
        {
            problems.Add("IDENTI_08");
        }
        // IDENTI_09
        if (Convert.ToDecimal(identityCheck.RatePercent ?? 0) > 8.85m)
        {
            problems.Add("IDENTI_09");
        }
        // IDENTI_10
        if (Convert.ToDecimal(identityCheck.FeeAmount ?? 0) > 250m)
        {
            problems.Add("IDENTI_10");
        }
        // IDENTI_11
        if (Convert.ToDecimal(identityCheck.Priority ?? 0) >= 13m)
        {
            problems.Add("IDENTI_11");
        }
        // IDENTI_12
        if (Convert.ToDecimal(identityCheck.Score ?? 0) > 24m)
        {
            problems.Add("IDENTI_12");
        }
        // IDENTI_13
        if (Convert.ToDecimal(identityCheck.Term ?? 0) > 34m)
        {
            problems.Add("IDENTI_13");
        }
        // IDENTI_14
        if (Convert.ToDecimal(identityCheck.Amount ?? 0) >= 500m)
        {
            problems.Add("IDENTI_14");
        }
        // IDENTI_15
        if (Convert.ToDecimal(identityCheck.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("IDENTI_15");
        }
        return problems;
    }
}
