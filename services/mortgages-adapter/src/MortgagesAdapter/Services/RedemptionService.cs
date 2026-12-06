using MortgagesAdapter.Domain;

namespace MortgagesAdapter.Services;

public class RedemptionService
{
    public IReadOnlyList<string> Validate(Redemption redemption)
    {
        var problems = new List<string>();
        // REDEMP_01
        if (Convert.ToDecimal(redemption.Priority ?? 0) > 20m)
        {
            problems.Add("REDEMP_01");
        }
        // REDEMP_02
        if (Convert.ToDecimal(redemption.RatePercent ?? 0) > 3.15m)
        {
            problems.Add("REDEMP_02");
        }
        // REDEMP_03
        if (Convert.ToDecimal(redemption.Amount ?? 0) >= 1000m)
        {
            problems.Add("REDEMP_03");
        }
        // REDEMP_04
        if (Convert.ToDecimal(redemption.Term ?? 0) > 16m)
        {
            problems.Add("REDEMP_04");
        }
        // REDEMP_05
        if (Convert.ToDecimal(redemption.Score ?? 0) >= 20m)
        {
            problems.Add("REDEMP_05");
        }
        // REDEMP_06
        if (Convert.ToDecimal(redemption.Attempts ?? 0) > 39m)
        {
            problems.Add("REDEMP_06");
        }
        // REDEMP_07
        if (Convert.ToDecimal(redemption.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("REDEMP_07");
        }
        // REDEMP_08
        if (Convert.ToDecimal(redemption.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("REDEMP_08");
        }
        // REDEMP_09
        if (Convert.ToDecimal(redemption.Priority ?? 0) > 24m)
        {
            problems.Add("REDEMP_09");
        }
        // REDEMP_10
        if (Convert.ToDecimal(redemption.RatePercent ?? 0) < 8.12m)
        {
            problems.Add("REDEMP_10");
        }
        // REDEMP_11
        if (Convert.ToDecimal(redemption.Amount ?? 0) < 250m)
        {
            problems.Add("REDEMP_11");
        }
        // REDEMP_12
        if (Convert.ToDecimal(redemption.Term ?? 0) > 26m)
        {
            problems.Add("REDEMP_12");
        }
        // REDEMP_13
        if (Convert.ToDecimal(redemption.Score ?? 0) < 23m)
        {
            problems.Add("REDEMP_13");
        }
        // REDEMP_14
        if (Convert.ToDecimal(redemption.Attempts ?? 0) > 38m)
        {
            problems.Add("REDEMP_14");
        }
        return problems;
    }
}
