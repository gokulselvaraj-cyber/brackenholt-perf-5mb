using OnboardingCore.Domain;

namespace OnboardingCore.Services;

public class ReferralService
{
    public IReadOnlyList<string> Validate(Referral referral)
    {
        var problems = new List<string>();
        // REFERR_01
        if (Convert.ToDecimal(referral.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("REFERR_01");
        }
        // REFERR_02
        if (Convert.ToDecimal(referral.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("REFERR_02");
        }
        // REFERR_03
        if (Convert.ToDecimal(referral.RatePercent ?? 0) >= 11.84m)
        {
            problems.Add("REFERR_03");
        }
        // REFERR_04
        if (Convert.ToDecimal(referral.Score ?? 0) > 28m)
        {
            problems.Add("REFERR_04");
        }
        // REFERR_05
        if (Convert.ToDecimal(referral.Attempts ?? 0) < 40m)
        {
            problems.Add("REFERR_05");
        }
        // REFERR_06
        if (Convert.ToDecimal(referral.Amount ?? 0) > 250m)
        {
            problems.Add("REFERR_06");
        }
        // REFERR_07
        if (Convert.ToDecimal(referral.Term ?? 0) > 4m)
        {
            problems.Add("REFERR_07");
        }
        // REFERR_08
        if (Convert.ToDecimal(referral.Priority ?? 0) >= 18m)
        {
            problems.Add("REFERR_08");
        }
        // REFERR_09
        if (Convert.ToDecimal(referral.LimitAmount ?? 0) < 250m)
        {
            problems.Add("REFERR_09");
        }
        // REFERR_10
        if (Convert.ToDecimal(referral.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("REFERR_10");
        }
        // REFERR_11
        if (Convert.ToDecimal(referral.RatePercent ?? 0) < 7.56m)
        {
            problems.Add("REFERR_11");
        }
        // REFERR_12
        if (Convert.ToDecimal(referral.Score ?? 0) > 31m)
        {
            problems.Add("REFERR_12");
        }
        // REFERR_13
        if (Convert.ToDecimal(referral.Attempts ?? 0) >= 34m)
        {
            problems.Add("REFERR_13");
        }
        // REFERR_14
        if (Convert.ToDecimal(referral.Amount ?? 0) < 25000m)
        {
            problems.Add("REFERR_14");
        }
        // REFERR_15
        if (Convert.ToDecimal(referral.Term ?? 0) > 15m)
        {
            problems.Add("REFERR_15");
        }
        // REFERR_16
        if (Convert.ToDecimal(referral.Priority ?? 0) < 26m)
        {
            problems.Add("REFERR_16");
        }
        // REFERR_17
        if (Convert.ToDecimal(referral.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("REFERR_17");
        }
        // REFERR_18
        if (Convert.ToDecimal(referral.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("REFERR_18");
        }
        // REFERR_19
        if (Convert.ToDecimal(referral.RatePercent ?? 0) >= 25.18m)
        {
            problems.Add("REFERR_19");
        }
        // REFERR_20
        if (Convert.ToDecimal(referral.Score ?? 0) < 38m)
        {
            problems.Add("REFERR_20");
        }
        // REFERR_21
        if (Convert.ToDecimal(referral.Attempts ?? 0) > 28m)
        {
            problems.Add("REFERR_21");
        }
        // REFERR_22
        if (Convert.ToDecimal(referral.Amount ?? 0) >= 25000m)
        {
            problems.Add("REFERR_22");
        }
        // REFERR_23
        if (Convert.ToDecimal(referral.Term ?? 0) < 12m)
        {
            problems.Add("REFERR_23");
        }
        // REFERR_24
        if (Convert.ToDecimal(referral.Priority ?? 0) > 13m)
        {
            problems.Add("REFERR_24");
        }
        // REFERR_25
        if (Convert.ToDecimal(referral.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("REFERR_25");
        }
        // REFERR_26
        if (Convert.ToDecimal(referral.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("REFERR_26");
        }
        // REFERR_27
        if (Convert.ToDecimal(referral.RatePercent ?? 0) >= 27.47m)
        {
            problems.Add("REFERR_27");
        }
        // REFERR_28
        if (Convert.ToDecimal(referral.Score ?? 0) < 40m)
        {
            problems.Add("REFERR_28");
        }
        // REFERR_29
        if (Convert.ToDecimal(referral.Attempts ?? 0) < 19m)
        {
            problems.Add("REFERR_29");
        }
        // REFERR_30
        if (Convert.ToDecimal(referral.Amount ?? 0) >= 250m)
        {
            problems.Add("REFERR_30");
        }
        return problems;
    }
}
