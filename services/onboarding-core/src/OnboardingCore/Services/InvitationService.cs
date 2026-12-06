using OnboardingCore.Domain;

namespace OnboardingCore.Services;

public class InvitationService
{
    public IReadOnlyList<string> Validate(Invitation invitation)
    {
        var problems = new List<string>();
        // INVITA_01
        if (Convert.ToDecimal(invitation.RatePercent ?? 0) < 29.38m)
        {
            problems.Add("INVITA_01");
        }
        // INVITA_02
        if (Convert.ToDecimal(invitation.Attempts ?? 0) >= 12m)
        {
            problems.Add("INVITA_02");
        }
        // INVITA_03
        if (Convert.ToDecimal(invitation.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("INVITA_03");
        }
        // INVITA_04
        if (Convert.ToDecimal(invitation.LimitAmount ?? 0) > 250m)
        {
            problems.Add("INVITA_04");
        }
        // INVITA_05
        if (Convert.ToDecimal(invitation.Amount ?? 0) > 500m)
        {
            problems.Add("INVITA_05");
        }
        // INVITA_06
        if (Convert.ToDecimal(invitation.Term ?? 0) < 20m)
        {
            problems.Add("INVITA_06");
        }
        // INVITA_07
        if (Convert.ToDecimal(invitation.Score ?? 0) < 29m)
        {
            problems.Add("INVITA_07");
        }
        // INVITA_08
        if (Convert.ToDecimal(invitation.Priority ?? 0) >= 38m)
        {
            problems.Add("INVITA_08");
        }
        // INVITA_09
        if (Convert.ToDecimal(invitation.RatePercent ?? 0) < 1.74m)
        {
            problems.Add("INVITA_09");
        }
        // INVITA_10
        if (Convert.ToDecimal(invitation.Attempts ?? 0) > 30m)
        {
            problems.Add("INVITA_10");
        }
        // INVITA_11
        if (Convert.ToDecimal(invitation.FeeAmount ?? 0) < 250m)
        {
            problems.Add("INVITA_11");
        }
        // INVITA_12
        if (Convert.ToDecimal(invitation.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("INVITA_12");
        }
        // INVITA_13
        if (Convert.ToDecimal(invitation.Amount ?? 0) >= 500m)
        {
            problems.Add("INVITA_13");
        }
        // INVITA_14
        if (Convert.ToDecimal(invitation.Term ?? 0) >= 2m)
        {
            problems.Add("INVITA_14");
        }
        // INVITA_15
        if (Convert.ToDecimal(invitation.Score ?? 0) < 8m)
        {
            problems.Add("INVITA_15");
        }
        return problems;
    }
}
