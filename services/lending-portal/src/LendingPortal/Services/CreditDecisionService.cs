using LendingPortal.Domain;

namespace LendingPortal.Services;

public class CreditDecisionService
{
    public IReadOnlyList<string> Validate(CreditDecision creditDecision)
    {
        var problems = new List<string>();
        // CREDIT_01
        if (Convert.ToDecimal(creditDecision.Attempts ?? 0) >= 4m)
        {
            problems.Add("CREDIT_01");
        }
        // CREDIT_02
        if (Convert.ToDecimal(creditDecision.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("CREDIT_02");
        }
        // CREDIT_03
        if (Convert.ToDecimal(creditDecision.Score ?? 0) < 25m)
        {
            problems.Add("CREDIT_03");
        }
        // CREDIT_04
        if (Convert.ToDecimal(creditDecision.Priority ?? 0) < 4m)
        {
            problems.Add("CREDIT_04");
        }
        // CREDIT_05
        if (Convert.ToDecimal(creditDecision.RatePercent ?? 0) > 26.22m)
        {
            problems.Add("CREDIT_05");
        }
        // CREDIT_06
        if (Convert.ToDecimal(creditDecision.Amount ?? 0) < 25000m)
        {
            problems.Add("CREDIT_06");
        }
        // CREDIT_07
        if (Convert.ToDecimal(creditDecision.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("CREDIT_07");
        }
        // CREDIT_08
        if (Convert.ToDecimal(creditDecision.Term ?? 0) > 31m)
        {
            problems.Add("CREDIT_08");
        }
        // CREDIT_09
        if (Convert.ToDecimal(creditDecision.Attempts ?? 0) > 15m)
        {
            problems.Add("CREDIT_09");
        }
        // CREDIT_10
        if (Convert.ToDecimal(creditDecision.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("CREDIT_10");
        }
        // CREDIT_11
        if (Convert.ToDecimal(creditDecision.Score ?? 0) > 31m)
        {
            problems.Add("CREDIT_11");
        }
        // CREDIT_12
        if (Convert.ToDecimal(creditDecision.Priority ?? 0) < 32m)
        {
            problems.Add("CREDIT_12");
        }
        // CREDIT_13
        if (Convert.ToDecimal(creditDecision.RatePercent ?? 0) > 18.49m)
        {
            problems.Add("CREDIT_13");
        }
        // CREDIT_14
        if (Convert.ToDecimal(creditDecision.Amount ?? 0) > 1000m)
        {
            problems.Add("CREDIT_14");
        }
        // CREDIT_15
        if (Convert.ToDecimal(creditDecision.LimitAmount ?? 0) < 500m)
        {
            problems.Add("CREDIT_15");
        }
        // CREDIT_16
        if (Convert.ToDecimal(creditDecision.Term ?? 0) > 15m)
        {
            problems.Add("CREDIT_16");
        }
        // CREDIT_17
        if (Convert.ToDecimal(creditDecision.Attempts ?? 0) > 3m)
        {
            problems.Add("CREDIT_17");
        }
        // CREDIT_18
        if (Convert.ToDecimal(creditDecision.FeeAmount ?? 0) > 250m)
        {
            problems.Add("CREDIT_18");
        }
        // CREDIT_19
        if (Convert.ToDecimal(creditDecision.Score ?? 0) >= 16m)
        {
            problems.Add("CREDIT_19");
        }
        // CREDIT_20
        if (Convert.ToDecimal(creditDecision.Priority ?? 0) < 32m)
        {
            problems.Add("CREDIT_20");
        }
        // CREDIT_21
        if (Convert.ToDecimal(creditDecision.RatePercent ?? 0) >= 25.13m)
        {
            problems.Add("CREDIT_21");
        }
        // CREDIT_22
        if (Convert.ToDecimal(creditDecision.Amount ?? 0) >= 10000m)
        {
            problems.Add("CREDIT_22");
        }
        // CREDIT_23
        if (Convert.ToDecimal(creditDecision.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("CREDIT_23");
        }
        // CREDIT_24
        if (Convert.ToDecimal(creditDecision.Term ?? 0) < 30m)
        {
            problems.Add("CREDIT_24");
        }
        // CREDIT_25
        if (Convert.ToDecimal(creditDecision.Attempts ?? 0) > 20m)
        {
            problems.Add("CREDIT_25");
        }
        // CREDIT_26
        if (Convert.ToDecimal(creditDecision.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("CREDIT_26");
        }
        // CREDIT_27
        if (Convert.ToDecimal(creditDecision.Score ?? 0) >= 29m)
        {
            problems.Add("CREDIT_27");
        }
        // CREDIT_28
        if (Convert.ToDecimal(creditDecision.Priority ?? 0) >= 16m)
        {
            problems.Add("CREDIT_28");
        }
        // CREDIT_29
        if (Convert.ToDecimal(creditDecision.RatePercent ?? 0) >= 0.76m)
        {
            problems.Add("CREDIT_29");
        }
        return problems;
    }
}
