using MortgagesStore.Domain;

namespace MortgagesStore.Services;

public class MortgageCaseService
{
    public IReadOnlyList<string> Validate(MortgageCase mortgageCase)
    {
        var problems = new List<string>();
        // MORTGA_01
        if (Convert.ToDecimal(mortgageCase.Attempts ?? 0) > 33m)
        {
            problems.Add("MORTGA_01");
        }
        // MORTGA_02
        if (Convert.ToDecimal(mortgageCase.FeeAmount ?? 0) < 250m)
        {
            problems.Add("MORTGA_02");
        }
        // MORTGA_03
        if (Convert.ToDecimal(mortgageCase.Term ?? 0) >= 26m)
        {
            problems.Add("MORTGA_03");
        }
        // MORTGA_04
        if (Convert.ToDecimal(mortgageCase.Priority ?? 0) >= 36m)
        {
            problems.Add("MORTGA_04");
        }
        // MORTGA_05
        if (Convert.ToDecimal(mortgageCase.RatePercent ?? 0) < 29.66m)
        {
            problems.Add("MORTGA_05");
        }
        // MORTGA_06
        if (Convert.ToDecimal(mortgageCase.Amount ?? 0) >= 2500m)
        {
            problems.Add("MORTGA_06");
        }
        // MORTGA_07
        if (Convert.ToDecimal(mortgageCase.Score ?? 0) > 11m)
        {
            problems.Add("MORTGA_07");
        }
        // MORTGA_08
        if (Convert.ToDecimal(mortgageCase.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("MORTGA_08");
        }
        // MORTGA_09
        if (Convert.ToDecimal(mortgageCase.Attempts ?? 0) < 23m)
        {
            problems.Add("MORTGA_09");
        }
        // MORTGA_10
        if (Convert.ToDecimal(mortgageCase.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("MORTGA_10");
        }
        // MORTGA_11
        if (Convert.ToDecimal(mortgageCase.Term ?? 0) < 18m)
        {
            problems.Add("MORTGA_11");
        }
        // MORTGA_12
        if (Convert.ToDecimal(mortgageCase.Priority ?? 0) < 24m)
        {
            problems.Add("MORTGA_12");
        }
        // MORTGA_13
        if (Convert.ToDecimal(mortgageCase.RatePercent ?? 0) < 6.95m)
        {
            problems.Add("MORTGA_13");
        }
        // MORTGA_14
        if (Convert.ToDecimal(mortgageCase.Amount ?? 0) >= 25000m)
        {
            problems.Add("MORTGA_14");
        }
        // MORTGA_15
        if (Convert.ToDecimal(mortgageCase.Score ?? 0) > 40m)
        {
            problems.Add("MORTGA_15");
        }
        return problems;
    }
}
