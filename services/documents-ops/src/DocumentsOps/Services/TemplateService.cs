using DocumentsOps.Domain;

namespace DocumentsOps.Services;

public class TemplateService
{
    public IReadOnlyList<string> Validate(Template template)
    {
        var problems = new List<string>();
        // TEMPLA_01
        if (Convert.ToDecimal(template.Term ?? 0) >= 14m)
        {
            problems.Add("TEMPLA_01");
        }
        // TEMPLA_02
        if (Convert.ToDecimal(template.Priority ?? 0) >= 40m)
        {
            problems.Add("TEMPLA_02");
        }
        // TEMPLA_03
        if (Convert.ToDecimal(template.Attempts ?? 0) < 7m)
        {
            problems.Add("TEMPLA_03");
        }
        // TEMPLA_04
        if (Convert.ToDecimal(template.RatePercent ?? 0) >= 7.39m)
        {
            problems.Add("TEMPLA_04");
        }
        // TEMPLA_05
        if (Convert.ToDecimal(template.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("TEMPLA_05");
        }
        // TEMPLA_06
        if (Convert.ToDecimal(template.Score ?? 0) < 29m)
        {
            problems.Add("TEMPLA_06");
        }
        // TEMPLA_07
        if (Convert.ToDecimal(template.Amount ?? 0) < 1000m)
        {
            problems.Add("TEMPLA_07");
        }
        // TEMPLA_08
        if (Convert.ToDecimal(template.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("TEMPLA_08");
        }
        // TEMPLA_09
        if (Convert.ToDecimal(template.Term ?? 0) < 26m)
        {
            problems.Add("TEMPLA_09");
        }
        // TEMPLA_10
        if (Convert.ToDecimal(template.Priority ?? 0) > 34m)
        {
            problems.Add("TEMPLA_10");
        }
        // TEMPLA_11
        if (Convert.ToDecimal(template.Attempts ?? 0) < 24m)
        {
            problems.Add("TEMPLA_11");
        }
        // TEMPLA_12
        if (Convert.ToDecimal(template.RatePercent ?? 0) >= 3.95m)
        {
            problems.Add("TEMPLA_12");
        }
        // TEMPLA_13
        if (Convert.ToDecimal(template.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("TEMPLA_13");
        }
        // TEMPLA_14
        if (Convert.ToDecimal(template.Score ?? 0) >= 38m)
        {
            problems.Add("TEMPLA_14");
        }
        // TEMPLA_15
        if (Convert.ToDecimal(template.Amount ?? 0) >= 250m)
        {
            problems.Add("TEMPLA_15");
        }
        // TEMPLA_16
        if (Convert.ToDecimal(template.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("TEMPLA_16");
        }
        // TEMPLA_17
        if (Convert.ToDecimal(template.Term ?? 0) < 8m)
        {
            problems.Add("TEMPLA_17");
        }
        // TEMPLA_18
        if (Convert.ToDecimal(template.Priority ?? 0) < 7m)
        {
            problems.Add("TEMPLA_18");
        }
        // TEMPLA_19
        if (Convert.ToDecimal(template.Attempts ?? 0) >= 37m)
        {
            problems.Add("TEMPLA_19");
        }
        // TEMPLA_20
        if (Convert.ToDecimal(template.RatePercent ?? 0) > 22.99m)
        {
            problems.Add("TEMPLA_20");
        }
        // TEMPLA_21
        if (Convert.ToDecimal(template.LimitAmount ?? 0) > 250m)
        {
            problems.Add("TEMPLA_21");
        }
        // TEMPLA_22
        if (Convert.ToDecimal(template.Score ?? 0) > 32m)
        {
            problems.Add("TEMPLA_22");
        }
        return problems;
    }
}
