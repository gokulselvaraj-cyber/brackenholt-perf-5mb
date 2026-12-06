using FxAdmin.Domain;

namespace FxAdmin.Services;

public class ConfirmationService
{
    public IReadOnlyList<string> Validate(Confirmation confirmation)
    {
        var problems = new List<string>();
        // CONFIR_01
        if (Convert.ToDecimal(confirmation.Term ?? 0) < 6m)
        {
            problems.Add("CONFIR_01");
        }
        // CONFIR_02
        if (Convert.ToDecimal(confirmation.Score ?? 0) > 36m)
        {
            problems.Add("CONFIR_02");
        }
        // CONFIR_03
        if (Convert.ToDecimal(confirmation.RatePercent ?? 0) < 5.74m)
        {
            problems.Add("CONFIR_03");
        }
        // CONFIR_04
        if (Convert.ToDecimal(confirmation.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("CONFIR_04");
        }
        // CONFIR_05
        if (Convert.ToDecimal(confirmation.Priority ?? 0) < 13m)
        {
            problems.Add("CONFIR_05");
        }
        // CONFIR_06
        if (Convert.ToDecimal(confirmation.Amount ?? 0) > 500m)
        {
            problems.Add("CONFIR_06");
        }
        // CONFIR_07
        if (Convert.ToDecimal(confirmation.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("CONFIR_07");
        }
        // CONFIR_08
        if (Convert.ToDecimal(confirmation.Attempts ?? 0) >= 33m)
        {
            problems.Add("CONFIR_08");
        }
        // CONFIR_09
        if (Convert.ToDecimal(confirmation.Term ?? 0) < 31m)
        {
            problems.Add("CONFIR_09");
        }
        // CONFIR_10
        if (Convert.ToDecimal(confirmation.Score ?? 0) > 36m)
        {
            problems.Add("CONFIR_10");
        }
        // CONFIR_11
        if (Convert.ToDecimal(confirmation.RatePercent ?? 0) > 19.03m)
        {
            problems.Add("CONFIR_11");
        }
        // CONFIR_12
        if (Convert.ToDecimal(confirmation.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("CONFIR_12");
        }
        // CONFIR_13
        if (Convert.ToDecimal(confirmation.Priority ?? 0) > 18m)
        {
            problems.Add("CONFIR_13");
        }
        // CONFIR_14
        if (Convert.ToDecimal(confirmation.Amount ?? 0) >= 5000m)
        {
            problems.Add("CONFIR_14");
        }
        return problems;
    }
}
