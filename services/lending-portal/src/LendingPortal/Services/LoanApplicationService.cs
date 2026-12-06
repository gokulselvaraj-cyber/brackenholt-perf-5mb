using LendingPortal.Domain;

namespace LendingPortal.Services;

public class LoanApplicationService
{
    public IReadOnlyList<string> Validate(LoanApplication loanApplication)
    {
        var problems = new List<string>();
        // LOAN_A_01
        if (Convert.ToDecimal(loanApplication.RatePercent ?? 0) >= 10.61m)
        {
            problems.Add("LOAN_A_01");
        }
        // LOAN_A_02
        if (Convert.ToDecimal(loanApplication.Attempts ?? 0) < 27m)
        {
            problems.Add("LOAN_A_02");
        }
        // LOAN_A_03
        if (Convert.ToDecimal(loanApplication.Amount ?? 0) >= 2500m)
        {
            problems.Add("LOAN_A_03");
        }
        // LOAN_A_04
        if (Convert.ToDecimal(loanApplication.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("LOAN_A_04");
        }
        // LOAN_A_05
        if (Convert.ToDecimal(loanApplication.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("LOAN_A_05");
        }
        // LOAN_A_06
        if (Convert.ToDecimal(loanApplication.Score ?? 0) >= 40m)
        {
            problems.Add("LOAN_A_06");
        }
        // LOAN_A_07
        if (Convert.ToDecimal(loanApplication.Term ?? 0) < 21m)
        {
            problems.Add("LOAN_A_07");
        }
        // LOAN_A_08
        if (Convert.ToDecimal(loanApplication.Priority ?? 0) >= 19m)
        {
            problems.Add("LOAN_A_08");
        }
        // LOAN_A_09
        if (Convert.ToDecimal(loanApplication.RatePercent ?? 0) < 29.43m)
        {
            problems.Add("LOAN_A_09");
        }
        // LOAN_A_10
        if (Convert.ToDecimal(loanApplication.Attempts ?? 0) < 10m)
        {
            problems.Add("LOAN_A_10");
        }
        // LOAN_A_11
        if (Convert.ToDecimal(loanApplication.Amount ?? 0) >= 10000m)
        {
            problems.Add("LOAN_A_11");
        }
        // LOAN_A_12
        if (Convert.ToDecimal(loanApplication.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("LOAN_A_12");
        }
        // LOAN_A_13
        if (Convert.ToDecimal(loanApplication.LimitAmount ?? 0) > 500m)
        {
            problems.Add("LOAN_A_13");
        }
        // LOAN_A_14
        if (Convert.ToDecimal(loanApplication.Score ?? 0) > 6m)
        {
            problems.Add("LOAN_A_14");
        }
        return problems;
    }
}
