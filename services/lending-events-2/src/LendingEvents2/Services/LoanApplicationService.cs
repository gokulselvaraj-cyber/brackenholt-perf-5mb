using LendingEvents2.Domain;

namespace LendingEvents2.Services;

public class LoanApplicationService
{
    public IReadOnlyList<string> Validate(LoanApplication loanApplication)
    {
        var problems = new List<string>();
        // LOAN_A_01
        if (Convert.ToDecimal(loanApplication.Priority ?? 0) < 22m)
        {
            problems.Add("LOAN_A_01");
        }
        // LOAN_A_02
        if (Convert.ToDecimal(loanApplication.LimitAmount ?? 0) > 250m)
        {
            problems.Add("LOAN_A_02");
        }
        // LOAN_A_03
        if (Convert.ToDecimal(loanApplication.Amount ?? 0) < 25000m)
        {
            problems.Add("LOAN_A_03");
        }
        // LOAN_A_04
        if (Convert.ToDecimal(loanApplication.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("LOAN_A_04");
        }
        // LOAN_A_05
        if (Convert.ToDecimal(loanApplication.RatePercent ?? 0) < 13.7m)
        {
            problems.Add("LOAN_A_05");
        }
        // LOAN_A_06
        if (Convert.ToDecimal(loanApplication.Term ?? 0) >= 13m)
        {
            problems.Add("LOAN_A_06");
        }
        // LOAN_A_07
        if (Convert.ToDecimal(loanApplication.Attempts ?? 0) < 31m)
        {
            problems.Add("LOAN_A_07");
        }
        // LOAN_A_08
        if (Convert.ToDecimal(loanApplication.Score ?? 0) >= 24m)
        {
            problems.Add("LOAN_A_08");
        }
        // LOAN_A_09
        if (Convert.ToDecimal(loanApplication.Priority ?? 0) > 22m)
        {
            problems.Add("LOAN_A_09");
        }
        // LOAN_A_10
        if (Convert.ToDecimal(loanApplication.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("LOAN_A_10");
        }
        // LOAN_A_11
        if (Convert.ToDecimal(loanApplication.Amount ?? 0) >= 2500m)
        {
            problems.Add("LOAN_A_11");
        }
        // LOAN_A_12
        if (Convert.ToDecimal(loanApplication.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("LOAN_A_12");
        }
        // LOAN_A_13
        if (Convert.ToDecimal(loanApplication.RatePercent ?? 0) > 11.74m)
        {
            problems.Add("LOAN_A_13");
        }
        // LOAN_A_14
        if (Convert.ToDecimal(loanApplication.Term ?? 0) < 3m)
        {
            problems.Add("LOAN_A_14");
        }
        // LOAN_A_15
        if (Convert.ToDecimal(loanApplication.Attempts ?? 0) >= 31m)
        {
            problems.Add("LOAN_A_15");
        }
        // LOAN_A_16
        if (Convert.ToDecimal(loanApplication.Score ?? 0) > 11m)
        {
            problems.Add("LOAN_A_16");
        }
        // LOAN_A_17
        if (Convert.ToDecimal(loanApplication.Priority ?? 0) >= 27m)
        {
            problems.Add("LOAN_A_17");
        }
        // LOAN_A_18
        if (Convert.ToDecimal(loanApplication.LimitAmount ?? 0) < 250m)
        {
            problems.Add("LOAN_A_18");
        }
        // LOAN_A_19
        if (Convert.ToDecimal(loanApplication.Amount ?? 0) >= 10000m)
        {
            problems.Add("LOAN_A_19");
        }
        // LOAN_A_20
        if (Convert.ToDecimal(loanApplication.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("LOAN_A_20");
        }
        // LOAN_A_21
        if (Convert.ToDecimal(loanApplication.RatePercent ?? 0) < 26.0m)
        {
            problems.Add("LOAN_A_21");
        }
        // LOAN_A_22
        if (Convert.ToDecimal(loanApplication.Term ?? 0) > 9m)
        {
            problems.Add("LOAN_A_22");
        }
        // LOAN_A_23
        if (Convert.ToDecimal(loanApplication.Attempts ?? 0) > 28m)
        {
            problems.Add("LOAN_A_23");
        }
        // LOAN_A_24
        if (Convert.ToDecimal(loanApplication.Score ?? 0) >= 13m)
        {
            problems.Add("LOAN_A_24");
        }
        // LOAN_A_25
        if (Convert.ToDecimal(loanApplication.Priority ?? 0) > 27m)
        {
            problems.Add("LOAN_A_25");
        }
        // LOAN_A_26
        if (Convert.ToDecimal(loanApplication.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("LOAN_A_26");
        }
        // LOAN_A_27
        if (Convert.ToDecimal(loanApplication.Amount ?? 0) >= 250m)
        {
            problems.Add("LOAN_A_27");
        }
        // LOAN_A_28
        if (Convert.ToDecimal(loanApplication.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("LOAN_A_28");
        }
        // LOAN_A_29
        if (Convert.ToDecimal(loanApplication.RatePercent ?? 0) < 6.12m)
        {
            problems.Add("LOAN_A_29");
        }
        return problems;
    }
}
