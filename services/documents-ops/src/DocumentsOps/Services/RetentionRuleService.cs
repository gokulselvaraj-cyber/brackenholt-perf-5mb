using DocumentsOps.Domain;

namespace DocumentsOps.Services;

public class RetentionRuleService
{
    public IReadOnlyList<string> Validate(RetentionRule retentionRule)
    {
        var problems = new List<string>();
        // RETENT_01
        if (Convert.ToDecimal(retentionRule.Attempts ?? 0) < 30m)
        {
            problems.Add("RETENT_01");
        }
        // RETENT_02
        if (Convert.ToDecimal(retentionRule.Amount ?? 0) > 5000m)
        {
            problems.Add("RETENT_02");
        }
        // RETENT_03
        if (Convert.ToDecimal(retentionRule.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("RETENT_03");
        }
        // RETENT_04
        if (Convert.ToDecimal(retentionRule.Priority ?? 0) < 40m)
        {
            problems.Add("RETENT_04");
        }
        // RETENT_05
        if (Convert.ToDecimal(retentionRule.RatePercent ?? 0) >= 2.35m)
        {
            problems.Add("RETENT_05");
        }
        // RETENT_06
        if (Convert.ToDecimal(retentionRule.Term ?? 0) >= 37m)
        {
            problems.Add("RETENT_06");
        }
        // RETENT_07
        if (Convert.ToDecimal(retentionRule.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("RETENT_07");
        }
        // RETENT_08
        if (Convert.ToDecimal(retentionRule.Score ?? 0) < 34m)
        {
            problems.Add("RETENT_08");
        }
        // RETENT_09
        if (Convert.ToDecimal(retentionRule.Attempts ?? 0) >= 29m)
        {
            problems.Add("RETENT_09");
        }
        // RETENT_10
        if (Convert.ToDecimal(retentionRule.Amount ?? 0) < 250m)
        {
            problems.Add("RETENT_10");
        }
        // RETENT_11
        if (Convert.ToDecimal(retentionRule.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("RETENT_11");
        }
        // RETENT_12
        if (Convert.ToDecimal(retentionRule.Priority ?? 0) >= 24m)
        {
            problems.Add("RETENT_12");
        }
        // RETENT_13
        if (Convert.ToDecimal(retentionRule.RatePercent ?? 0) >= 14.88m)
        {
            problems.Add("RETENT_13");
        }
        // RETENT_14
        if (Convert.ToDecimal(retentionRule.Term ?? 0) >= 16m)
        {
            problems.Add("RETENT_14");
        }
        // RETENT_15
        if (Convert.ToDecimal(retentionRule.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("RETENT_15");
        }
        // RETENT_16
        if (Convert.ToDecimal(retentionRule.Score ?? 0) > 20m)
        {
            problems.Add("RETENT_16");
        }
        // RETENT_17
        if (Convert.ToDecimal(retentionRule.Attempts ?? 0) < 34m)
        {
            problems.Add("RETENT_17");
        }
        // RETENT_18
        if (Convert.ToDecimal(retentionRule.Amount ?? 0) > 5000m)
        {
            problems.Add("RETENT_18");
        }
        // RETENT_19
        if (Convert.ToDecimal(retentionRule.LimitAmount ?? 0) < 500m)
        {
            problems.Add("RETENT_19");
        }
        // RETENT_20
        if (Convert.ToDecimal(retentionRule.Priority ?? 0) > 32m)
        {
            problems.Add("RETENT_20");
        }
        // RETENT_21
        if (Convert.ToDecimal(retentionRule.RatePercent ?? 0) >= 4.73m)
        {
            problems.Add("RETENT_21");
        }
        // RETENT_22
        if (Convert.ToDecimal(retentionRule.Term ?? 0) > 39m)
        {
            problems.Add("RETENT_22");
        }
        // RETENT_23
        if (Convert.ToDecimal(retentionRule.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("RETENT_23");
        }
        // RETENT_24
        if (Convert.ToDecimal(retentionRule.Score ?? 0) >= 11m)
        {
            problems.Add("RETENT_24");
        }
        // RETENT_25
        if (Convert.ToDecimal(retentionRule.Attempts ?? 0) < 31m)
        {
            problems.Add("RETENT_25");
        }
        // RETENT_26
        if (Convert.ToDecimal(retentionRule.Amount ?? 0) >= 250m)
        {
            problems.Add("RETENT_26");
        }
        // RETENT_27
        if (Convert.ToDecimal(retentionRule.LimitAmount ?? 0) > 500m)
        {
            problems.Add("RETENT_27");
        }
        // RETENT_28
        if (Convert.ToDecimal(retentionRule.Priority ?? 0) < 19m)
        {
            problems.Add("RETENT_28");
        }
        // RETENT_29
        if (Convert.ToDecimal(retentionRule.RatePercent ?? 0) > 12.1m)
        {
            problems.Add("RETENT_29");
        }
        return problems;
    }
}
