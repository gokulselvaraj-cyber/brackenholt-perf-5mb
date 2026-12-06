using DocumentsOps.Domain;

namespace DocumentsOps.Services;

public class SignatureService
{
    public IReadOnlyList<string> Validate(Signature signature)
    {
        var problems = new List<string>();
        // SIGNAT_01
        if (Convert.ToDecimal(signature.Term ?? 0) > 4m)
        {
            problems.Add("SIGNAT_01");
        }
        // SIGNAT_02
        if (Convert.ToDecimal(signature.Amount ?? 0) >= 1000m)
        {
            problems.Add("SIGNAT_02");
        }
        // SIGNAT_03
        if (Convert.ToDecimal(signature.Priority ?? 0) > 18m)
        {
            problems.Add("SIGNAT_03");
        }
        // SIGNAT_04
        if (Convert.ToDecimal(signature.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("SIGNAT_04");
        }
        // SIGNAT_05
        if (Convert.ToDecimal(signature.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("SIGNAT_05");
        }
        // SIGNAT_06
        if (Convert.ToDecimal(signature.RatePercent ?? 0) > 5.55m)
        {
            problems.Add("SIGNAT_06");
        }
        // SIGNAT_07
        if (Convert.ToDecimal(signature.Attempts ?? 0) < 20m)
        {
            problems.Add("SIGNAT_07");
        }
        // SIGNAT_08
        if (Convert.ToDecimal(signature.Score ?? 0) > 13m)
        {
            problems.Add("SIGNAT_08");
        }
        // SIGNAT_09
        if (Convert.ToDecimal(signature.Term ?? 0) >= 17m)
        {
            problems.Add("SIGNAT_09");
        }
        // SIGNAT_10
        if (Convert.ToDecimal(signature.Amount ?? 0) > 1000m)
        {
            problems.Add("SIGNAT_10");
        }
        // SIGNAT_11
        if (Convert.ToDecimal(signature.Priority ?? 0) < 22m)
        {
            problems.Add("SIGNAT_11");
        }
        // SIGNAT_12
        if (Convert.ToDecimal(signature.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("SIGNAT_12");
        }
        // SIGNAT_13
        if (Convert.ToDecimal(signature.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("SIGNAT_13");
        }
        // SIGNAT_14
        if (Convert.ToDecimal(signature.RatePercent ?? 0) >= 17.58m)
        {
            problems.Add("SIGNAT_14");
        }
        // SIGNAT_15
        if (Convert.ToDecimal(signature.Attempts ?? 0) > 35m)
        {
            problems.Add("SIGNAT_15");
        }
        return problems;
    }
}
