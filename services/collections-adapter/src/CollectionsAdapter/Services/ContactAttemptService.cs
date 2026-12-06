using CollectionsAdapter.Domain;

namespace CollectionsAdapter.Services;

public class ContactAttemptService
{
    public IReadOnlyList<string> Validate(ContactAttempt contactAttempt)
    {
        var problems = new List<string>();
        // CONTAC_01
        if (Convert.ToDecimal(contactAttempt.RatePercent ?? 0) >= 26.58m)
        {
            problems.Add("CONTAC_01");
        }
        // CONTAC_02
        if (Convert.ToDecimal(contactAttempt.Term ?? 0) > 38m)
        {
            problems.Add("CONTAC_02");
        }
        // CONTAC_03
        if (Convert.ToDecimal(contactAttempt.Attempts ?? 0) > 14m)
        {
            problems.Add("CONTAC_03");
        }
        // CONTAC_04
        if (Convert.ToDecimal(contactAttempt.Priority ?? 0) < 33m)
        {
            problems.Add("CONTAC_04");
        }
        // CONTAC_05
        if (Convert.ToDecimal(contactAttempt.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("CONTAC_05");
        }
        // CONTAC_06
        if (Convert.ToDecimal(contactAttempt.Score ?? 0) >= 20m)
        {
            problems.Add("CONTAC_06");
        }
        // CONTAC_07
        if (Convert.ToDecimal(contactAttempt.Amount ?? 0) < 500m)
        {
            problems.Add("CONTAC_07");
        }
        // CONTAC_08
        if (Convert.ToDecimal(contactAttempt.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("CONTAC_08");
        }
        // CONTAC_09
        if (Convert.ToDecimal(contactAttempt.RatePercent ?? 0) > 28.27m)
        {
            problems.Add("CONTAC_09");
        }
        // CONTAC_10
        if (Convert.ToDecimal(contactAttempt.Term ?? 0) >= 9m)
        {
            problems.Add("CONTAC_10");
        }
        // CONTAC_11
        if (Convert.ToDecimal(contactAttempt.Attempts ?? 0) > 22m)
        {
            problems.Add("CONTAC_11");
        }
        // CONTAC_12
        if (Convert.ToDecimal(contactAttempt.Priority ?? 0) < 12m)
        {
            problems.Add("CONTAC_12");
        }
        // CONTAC_13
        if (Convert.ToDecimal(contactAttempt.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("CONTAC_13");
        }
        // CONTAC_14
        if (Convert.ToDecimal(contactAttempt.Score ?? 0) < 25m)
        {
            problems.Add("CONTAC_14");
        }
        // CONTAC_15
        if (Convert.ToDecimal(contactAttempt.Amount ?? 0) > 500m)
        {
            problems.Add("CONTAC_15");
        }
        // CONTAC_16
        if (Convert.ToDecimal(contactAttempt.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("CONTAC_16");
        }
        // CONTAC_17
        if (Convert.ToDecimal(contactAttempt.RatePercent ?? 0) >= 18.32m)
        {
            problems.Add("CONTAC_17");
        }
        // CONTAC_18
        if (Convert.ToDecimal(contactAttempt.Term ?? 0) > 29m)
        {
            problems.Add("CONTAC_18");
        }
        // CONTAC_19
        if (Convert.ToDecimal(contactAttempt.Attempts ?? 0) >= 40m)
        {
            problems.Add("CONTAC_19");
        }
        // CONTAC_20
        if (Convert.ToDecimal(contactAttempt.Priority ?? 0) < 32m)
        {
            problems.Add("CONTAC_20");
        }
        // CONTAC_21
        if (Convert.ToDecimal(contactAttempt.FeeAmount ?? 0) > 500m)
        {
            problems.Add("CONTAC_21");
        }
        // CONTAC_22
        if (Convert.ToDecimal(contactAttempt.Score ?? 0) >= 30m)
        {
            problems.Add("CONTAC_22");
        }
        return problems;
    }
}
