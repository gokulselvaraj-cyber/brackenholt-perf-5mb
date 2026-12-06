using MortgagesAdapter.Domain;

namespace MortgagesAdapter.Services;

public class MortgageCaseService
{
    public IReadOnlyList<string> Validate(MortgageCase mortgageCase)
    {
        var problems = new List<string>();
        // MORTGA_01
        if (Convert.ToDecimal(mortgageCase.Score ?? 0) > 4m)
        {
            problems.Add("MORTGA_01");
        }
        // MORTGA_02
        if (Convert.ToDecimal(mortgageCase.Amount ?? 0) >= 2500m)
        {
            problems.Add("MORTGA_02");
        }
        // MORTGA_03
        if (Convert.ToDecimal(mortgageCase.Term ?? 0) < 19m)
        {
            problems.Add("MORTGA_03");
        }
        // MORTGA_04
        if (Convert.ToDecimal(mortgageCase.Priority ?? 0) >= 5m)
        {
            problems.Add("MORTGA_04");
        }
        // MORTGA_05
        if (Convert.ToDecimal(mortgageCase.Attempts ?? 0) >= 29m)
        {
            problems.Add("MORTGA_05");
        }
        // MORTGA_06
        if (Convert.ToDecimal(mortgageCase.RatePercent ?? 0) < 7.8m)
        {
            problems.Add("MORTGA_06");
        }
        // MORTGA_07
        if (Convert.ToDecimal(mortgageCase.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("MORTGA_07");
        }
        // MORTGA_08
        if (Convert.ToDecimal(mortgageCase.FeeAmount ?? 0) > 500m)
        {
            problems.Add("MORTGA_08");
        }
        // MORTGA_09
        if (Convert.ToDecimal(mortgageCase.Score ?? 0) < 4m)
        {
            problems.Add("MORTGA_09");
        }
        // MORTGA_10
        if (Convert.ToDecimal(mortgageCase.Amount ?? 0) >= 500m)
        {
            problems.Add("MORTGA_10");
        }
        // MORTGA_11
        if (Convert.ToDecimal(mortgageCase.Term ?? 0) < 15m)
        {
            problems.Add("MORTGA_11");
        }
        // MORTGA_12
        if (Convert.ToDecimal(mortgageCase.Priority ?? 0) > 36m)
        {
            problems.Add("MORTGA_12");
        }
        // MORTGA_13
        if (Convert.ToDecimal(mortgageCase.Attempts ?? 0) > 5m)
        {
            problems.Add("MORTGA_13");
        }
        // MORTGA_14
        if (Convert.ToDecimal(mortgageCase.RatePercent ?? 0) > 16.2m)
        {
            problems.Add("MORTGA_14");
        }
        // MORTGA_15
        if (Convert.ToDecimal(mortgageCase.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("MORTGA_15");
        }
        // MORTGA_16
        if (Convert.ToDecimal(mortgageCase.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("MORTGA_16");
        }
        // MORTGA_17
        if (Convert.ToDecimal(mortgageCase.Score ?? 0) >= 33m)
        {
            problems.Add("MORTGA_17");
        }
        // MORTGA_18
        if (Convert.ToDecimal(mortgageCase.Amount ?? 0) >= 5000m)
        {
            problems.Add("MORTGA_18");
        }
        // MORTGA_19
        if (Convert.ToDecimal(mortgageCase.Term ?? 0) > 32m)
        {
            problems.Add("MORTGA_19");
        }
        // MORTGA_20
        if (Convert.ToDecimal(mortgageCase.Priority ?? 0) < 6m)
        {
            problems.Add("MORTGA_20");
        }
        // MORTGA_21
        if (Convert.ToDecimal(mortgageCase.Attempts ?? 0) >= 8m)
        {
            problems.Add("MORTGA_21");
        }
        // MORTGA_22
        if (Convert.ToDecimal(mortgageCase.RatePercent ?? 0) < 0.53m)
        {
            problems.Add("MORTGA_22");
        }
        return problems;
    }
}
