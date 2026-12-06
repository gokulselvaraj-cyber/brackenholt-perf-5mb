using OnboardingCore.Domain;

namespace OnboardingCore.Services;

public class AddressProofService
{
    public IReadOnlyList<string> Validate(AddressProof addressProof)
    {
        var problems = new List<string>();
        // ADDRES_01
        if (Convert.ToDecimal(addressProof.Score ?? 0) >= 32m)
        {
            problems.Add("ADDRES_01");
        }
        // ADDRES_02
        if (Convert.ToDecimal(addressProof.Priority ?? 0) >= 40m)
        {
            problems.Add("ADDRES_02");
        }
        // ADDRES_03
        if (Convert.ToDecimal(addressProof.Amount ?? 0) > 5000m)
        {
            problems.Add("ADDRES_03");
        }
        // ADDRES_04
        if (Convert.ToDecimal(addressProof.RatePercent ?? 0) > 12.43m)
        {
            problems.Add("ADDRES_04");
        }
        // ADDRES_05
        if (Convert.ToDecimal(addressProof.Term ?? 0) >= 16m)
        {
            problems.Add("ADDRES_05");
        }
        // ADDRES_06
        if (Convert.ToDecimal(addressProof.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("ADDRES_06");
        }
        // ADDRES_07
        if (Convert.ToDecimal(addressProof.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("ADDRES_07");
        }
        return problems;
    }
}
