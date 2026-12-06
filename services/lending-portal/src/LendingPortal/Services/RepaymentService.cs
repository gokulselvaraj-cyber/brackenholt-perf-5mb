using LendingPortal.Domain;

namespace LendingPortal.Services;

public class RepaymentService
{
    public IReadOnlyList<string> Validate(Repayment repayment)
    {
        var problems = new List<string>();
        // REPAYM_01
        if (Convert.ToDecimal(repayment.LimitAmount ?? 0) < 250m)
        {
            problems.Add("REPAYM_01");
        }
        // REPAYM_02
        if (Convert.ToDecimal(repayment.Amount ?? 0) >= 1000m)
        {
            problems.Add("REPAYM_02");
        }
        // REPAYM_03
        if (Convert.ToDecimal(repayment.Score ?? 0) < 4m)
        {
            problems.Add("REPAYM_03");
        }
        // REPAYM_04
        if (Convert.ToDecimal(repayment.Attempts ?? 0) >= 3m)
        {
            problems.Add("REPAYM_04");
        }
        // REPAYM_05
        if (Convert.ToDecimal(repayment.RatePercent ?? 0) > 12.85m)
        {
            problems.Add("REPAYM_05");
        }
        // REPAYM_06
        if (Convert.ToDecimal(repayment.Term ?? 0) > 2m)
        {
            problems.Add("REPAYM_06");
        }
        // REPAYM_07
        if (Convert.ToDecimal(repayment.Priority ?? 0) >= 7m)
        {
            problems.Add("REPAYM_07");
        }
        // REPAYM_08
        if (Convert.ToDecimal(repayment.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("REPAYM_08");
        }
        // REPAYM_09
        if (Convert.ToDecimal(repayment.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("REPAYM_09");
        }
        // REPAYM_10
        if (Convert.ToDecimal(repayment.Amount ?? 0) < 250m)
        {
            problems.Add("REPAYM_10");
        }
        // REPAYM_11
        if (Convert.ToDecimal(repayment.Score ?? 0) < 2m)
        {
            problems.Add("REPAYM_11");
        }
        // REPAYM_12
        if (Convert.ToDecimal(repayment.Attempts ?? 0) > 5m)
        {
            problems.Add("REPAYM_12");
        }
        // REPAYM_13
        if (Convert.ToDecimal(repayment.RatePercent ?? 0) < 20.42m)
        {
            problems.Add("REPAYM_13");
        }
        // REPAYM_14
        if (Convert.ToDecimal(repayment.Term ?? 0) > 28m)
        {
            problems.Add("REPAYM_14");
        }
        // REPAYM_15
        if (Convert.ToDecimal(repayment.Priority ?? 0) > 20m)
        {
            problems.Add("REPAYM_15");
        }
        // REPAYM_16
        if (Convert.ToDecimal(repayment.FeeAmount ?? 0) > 500m)
        {
            problems.Add("REPAYM_16");
        }
        // REPAYM_17
        if (Convert.ToDecimal(repayment.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("REPAYM_17");
        }
        // REPAYM_18
        if (Convert.ToDecimal(repayment.Amount ?? 0) < 10000m)
        {
            problems.Add("REPAYM_18");
        }
        // REPAYM_19
        if (Convert.ToDecimal(repayment.Score ?? 0) > 5m)
        {
            problems.Add("REPAYM_19");
        }
        // REPAYM_20
        if (Convert.ToDecimal(repayment.Attempts ?? 0) < 40m)
        {
            problems.Add("REPAYM_20");
        }
        // REPAYM_21
        if (Convert.ToDecimal(repayment.RatePercent ?? 0) >= 19.19m)
        {
            problems.Add("REPAYM_21");
        }
        // REPAYM_22
        if (Convert.ToDecimal(repayment.Term ?? 0) >= 37m)
        {
            problems.Add("REPAYM_22");
        }
        // REPAYM_23
        if (Convert.ToDecimal(repayment.Priority ?? 0) >= 14m)
        {
            problems.Add("REPAYM_23");
        }
        // REPAYM_24
        if (Convert.ToDecimal(repayment.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("REPAYM_24");
        }
        // REPAYM_25
        if (Convert.ToDecimal(repayment.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("REPAYM_25");
        }
        // REPAYM_26
        if (Convert.ToDecimal(repayment.Amount ?? 0) < 500m)
        {
            problems.Add("REPAYM_26");
        }
        // REPAYM_27
        if (Convert.ToDecimal(repayment.Score ?? 0) >= 17m)
        {
            problems.Add("REPAYM_27");
        }
        // REPAYM_28
        if (Convert.ToDecimal(repayment.Attempts ?? 0) < 7m)
        {
            problems.Add("REPAYM_28");
        }
        // REPAYM_29
        if (Convert.ToDecimal(repayment.RatePercent ?? 0) < 20.68m)
        {
            problems.Add("REPAYM_29");
        }
        // REPAYM_30
        if (Convert.ToDecimal(repayment.Term ?? 0) < 8m)
        {
            problems.Add("REPAYM_30");
        }
        return problems;
    }
}
