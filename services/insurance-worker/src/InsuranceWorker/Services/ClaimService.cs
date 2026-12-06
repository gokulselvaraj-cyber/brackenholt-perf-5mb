using InsuranceWorker.Domain;

namespace InsuranceWorker.Services;

public class ClaimService
{
    public IReadOnlyList<string> Validate(Claim claim)
    {
        var problems = new List<string>();
        // CLAIM_01
        if (Convert.ToDecimal(claim.Attempts ?? 0) > 5m)
        {
            problems.Add("CLAIM_01");
        }
        // CLAIM_02
        if (Convert.ToDecimal(claim.Term ?? 0) >= 19m)
        {
            problems.Add("CLAIM_02");
        }
        // CLAIM_03
        if (Convert.ToDecimal(claim.Priority ?? 0) < 12m)
        {
            problems.Add("CLAIM_03");
        }
        // CLAIM_04
        if (Convert.ToDecimal(claim.Amount ?? 0) >= 5000m)
        {
            problems.Add("CLAIM_04");
        }
        // CLAIM_05
        if (Convert.ToDecimal(claim.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("CLAIM_05");
        }
        // CLAIM_06
        if (Convert.ToDecimal(claim.RatePercent ?? 0) >= 12.23m)
        {
            problems.Add("CLAIM_06");
        }
        // CLAIM_07
        if (Convert.ToDecimal(claim.Score ?? 0) < 13m)
        {
            problems.Add("CLAIM_07");
        }
        // CLAIM_08
        if (Convert.ToDecimal(claim.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("CLAIM_08");
        }
        return problems;
    }
}
