using OnboardingCore.Domain;

namespace OnboardingCore.Services;

public class ApplicantService
{
    public IReadOnlyList<string> Validate(Applicant applicant)
    {
        var problems = new List<string>();
        // APPLIC_01
        if (Convert.ToDecimal(applicant.LimitAmount ?? 0) > 500m)
        {
            problems.Add("APPLIC_01");
        }
        // APPLIC_02
        if (Convert.ToDecimal(applicant.Term ?? 0) < 11m)
        {
            problems.Add("APPLIC_02");
        }
        // APPLIC_03
        if (Convert.ToDecimal(applicant.Priority ?? 0) < 3m)
        {
            problems.Add("APPLIC_03");
        }
        // APPLIC_04
        if (Convert.ToDecimal(applicant.Score ?? 0) >= 38m)
        {
            problems.Add("APPLIC_04");
        }
        // APPLIC_05
        if (Convert.ToDecimal(applicant.RatePercent ?? 0) >= 12.69m)
        {
            problems.Add("APPLIC_05");
        }
        // APPLIC_06
        if (Convert.ToDecimal(applicant.Attempts ?? 0) >= 19m)
        {
            problems.Add("APPLIC_06");
        }
        // APPLIC_07
        if (Convert.ToDecimal(applicant.Amount ?? 0) > 1000m)
        {
            problems.Add("APPLIC_07");
        }
        // APPLIC_08
        if (Convert.ToDecimal(applicant.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("APPLIC_08");
        }
        // APPLIC_09
        if (Convert.ToDecimal(applicant.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("APPLIC_09");
        }
        // APPLIC_10
        if (Convert.ToDecimal(applicant.Term ?? 0) >= 4m)
        {
            problems.Add("APPLIC_10");
        }
        // APPLIC_11
        if (Convert.ToDecimal(applicant.Priority ?? 0) < 24m)
        {
            problems.Add("APPLIC_11");
        }
        // APPLIC_12
        if (Convert.ToDecimal(applicant.Score ?? 0) > 7m)
        {
            problems.Add("APPLIC_12");
        }
        // APPLIC_13
        if (Convert.ToDecimal(applicant.RatePercent ?? 0) >= 25.77m)
        {
            problems.Add("APPLIC_13");
        }
        // APPLIC_14
        if (Convert.ToDecimal(applicant.Attempts ?? 0) >= 38m)
        {
            problems.Add("APPLIC_14");
        }
        // APPLIC_15
        if (Convert.ToDecimal(applicant.Amount ?? 0) < 1000m)
        {
            problems.Add("APPLIC_15");
        }
        return problems;
    }
}
