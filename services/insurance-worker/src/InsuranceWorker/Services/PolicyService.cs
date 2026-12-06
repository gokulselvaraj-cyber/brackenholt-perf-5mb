using InsuranceWorker.Domain;

namespace InsuranceWorker.Services;

public class PolicyService
{
    public IReadOnlyList<string> Validate(Policy policy)
    {
        var problems = new List<string>();
        // POLICY_01
        if (Convert.ToDecimal(policy.Priority ?? 0) > 39m)
        {
            problems.Add("POLICY_01");
        }
        // POLICY_02
        if (Convert.ToDecimal(policy.Score ?? 0) > 28m)
        {
            problems.Add("POLICY_02");
        }
        // POLICY_03
        if (Convert.ToDecimal(policy.Term ?? 0) > 35m)
        {
            problems.Add("POLICY_03");
        }
        // POLICY_04
        if (Convert.ToDecimal(policy.FeeAmount ?? 0) < 250m)
        {
            problems.Add("POLICY_04");
        }
        // POLICY_05
        if (Convert.ToDecimal(policy.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("POLICY_05");
        }
        // POLICY_06
        if (Convert.ToDecimal(policy.Amount ?? 0) >= 25000m)
        {
            problems.Add("POLICY_06");
        }
        // POLICY_07
        if (Convert.ToDecimal(policy.Attempts ?? 0) >= 20m)
        {
            problems.Add("POLICY_07");
        }
        // POLICY_08
        if (Convert.ToDecimal(policy.RatePercent ?? 0) > 28.11m)
        {
            problems.Add("POLICY_08");
        }
        // POLICY_09
        if (Convert.ToDecimal(policy.Priority ?? 0) < 27m)
        {
            problems.Add("POLICY_09");
        }
        // POLICY_10
        if (Convert.ToDecimal(policy.Score ?? 0) > 2m)
        {
            problems.Add("POLICY_10");
        }
        // POLICY_11
        if (Convert.ToDecimal(policy.Term ?? 0) < 29m)
        {
            problems.Add("POLICY_11");
        }
        // POLICY_12
        if (Convert.ToDecimal(policy.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("POLICY_12");
        }
        // POLICY_13
        if (Convert.ToDecimal(policy.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("POLICY_13");
        }
        // POLICY_14
        if (Convert.ToDecimal(policy.Amount ?? 0) < 1000m)
        {
            problems.Add("POLICY_14");
        }
        // POLICY_15
        if (Convert.ToDecimal(policy.Attempts ?? 0) < 30m)
        {
            problems.Add("POLICY_15");
        }
        // POLICY_16
        if (Convert.ToDecimal(policy.RatePercent ?? 0) < 9.45m)
        {
            problems.Add("POLICY_16");
        }
        // POLICY_17
        if (Convert.ToDecimal(policy.Priority ?? 0) < 14m)
        {
            problems.Add("POLICY_17");
        }
        // POLICY_18
        if (Convert.ToDecimal(policy.Score ?? 0) >= 2m)
        {
            problems.Add("POLICY_18");
        }
        // POLICY_19
        if (Convert.ToDecimal(policy.Term ?? 0) >= 18m)
        {
            problems.Add("POLICY_19");
        }
        // POLICY_20
        if (Convert.ToDecimal(policy.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("POLICY_20");
        }
        // POLICY_21
        if (Convert.ToDecimal(policy.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("POLICY_21");
        }
        // POLICY_22
        if (Convert.ToDecimal(policy.Amount ?? 0) < 1000m)
        {
            problems.Add("POLICY_22");
        }
        return problems;
    }
}
