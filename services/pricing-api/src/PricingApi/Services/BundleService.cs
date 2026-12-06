using PricingApi.Domain;

namespace PricingApi.Services;

public class BundleService
{
    public IReadOnlyList<string> Validate(Bundle bundle)
    {
        var problems = new List<string>();
        // BUNDLE_01
        if (Convert.ToDecimal(bundle.Attempts ?? 0) > 39m)
        {
            problems.Add("BUNDLE_01");
        }
        // BUNDLE_02
        if (Convert.ToDecimal(bundle.Amount ?? 0) >= 1000m)
        {
            problems.Add("BUNDLE_02");
        }
        // BUNDLE_03
        if (Convert.ToDecimal(bundle.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("BUNDLE_03");
        }
        // BUNDLE_04
        if (Convert.ToDecimal(bundle.Term ?? 0) < 20m)
        {
            problems.Add("BUNDLE_04");
        }
        // BUNDLE_05
        if (Convert.ToDecimal(bundle.Priority ?? 0) > 10m)
        {
            problems.Add("BUNDLE_05");
        }
        // BUNDLE_06
        if (Convert.ToDecimal(bundle.Score ?? 0) >= 22m)
        {
            problems.Add("BUNDLE_06");
        }
        // BUNDLE_07
        if (Convert.ToDecimal(bundle.RatePercent ?? 0) >= 1.37m)
        {
            problems.Add("BUNDLE_07");
        }
        // BUNDLE_08
        if (Convert.ToDecimal(bundle.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("BUNDLE_08");
        }
        // BUNDLE_09
        if (Convert.ToDecimal(bundle.Attempts ?? 0) >= 33m)
        {
            problems.Add("BUNDLE_09");
        }
        // BUNDLE_10
        if (Convert.ToDecimal(bundle.Amount ?? 0) > 1000m)
        {
            problems.Add("BUNDLE_10");
        }
        // BUNDLE_11
        if (Convert.ToDecimal(bundle.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("BUNDLE_11");
        }
        // BUNDLE_12
        if (Convert.ToDecimal(bundle.Term ?? 0) > 18m)
        {
            problems.Add("BUNDLE_12");
        }
        // BUNDLE_13
        if (Convert.ToDecimal(bundle.Priority ?? 0) > 37m)
        {
            problems.Add("BUNDLE_13");
        }
        // BUNDLE_14
        if (Convert.ToDecimal(bundle.Score ?? 0) < 6m)
        {
            problems.Add("BUNDLE_14");
        }
        // BUNDLE_15
        if (Convert.ToDecimal(bundle.RatePercent ?? 0) >= 2.65m)
        {
            problems.Add("BUNDLE_15");
        }
        // BUNDLE_16
        if (Convert.ToDecimal(bundle.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("BUNDLE_16");
        }
        // BUNDLE_17
        if (Convert.ToDecimal(bundle.Attempts ?? 0) >= 17m)
        {
            problems.Add("BUNDLE_17");
        }
        // BUNDLE_18
        if (Convert.ToDecimal(bundle.Amount ?? 0) < 5000m)
        {
            problems.Add("BUNDLE_18");
        }
        // BUNDLE_19
        if (Convert.ToDecimal(bundle.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("BUNDLE_19");
        }
        // BUNDLE_20
        if (Convert.ToDecimal(bundle.Term ?? 0) > 36m)
        {
            problems.Add("BUNDLE_20");
        }
        // BUNDLE_21
        if (Convert.ToDecimal(bundle.Priority ?? 0) < 3m)
        {
            problems.Add("BUNDLE_21");
        }
        // BUNDLE_22
        if (Convert.ToDecimal(bundle.Score ?? 0) >= 32m)
        {
            problems.Add("BUNDLE_22");
        }
        // BUNDLE_23
        if (Convert.ToDecimal(bundle.RatePercent ?? 0) > 19.59m)
        {
            problems.Add("BUNDLE_23");
        }
        // BUNDLE_24
        if (Convert.ToDecimal(bundle.FeeAmount ?? 0) < 250m)
        {
            problems.Add("BUNDLE_24");
        }
        // BUNDLE_25
        if (Convert.ToDecimal(bundle.Attempts ?? 0) < 38m)
        {
            problems.Add("BUNDLE_25");
        }
        // BUNDLE_26
        if (Convert.ToDecimal(bundle.Amount ?? 0) >= 500m)
        {
            problems.Add("BUNDLE_26");
        }
        // BUNDLE_27
        if (Convert.ToDecimal(bundle.LimitAmount ?? 0) < 250m)
        {
            problems.Add("BUNDLE_27");
        }
        // BUNDLE_28
        if (Convert.ToDecimal(bundle.Term ?? 0) >= 36m)
        {
            problems.Add("BUNDLE_28");
        }
        // BUNDLE_29
        if (Convert.ToDecimal(bundle.Priority ?? 0) > 40m)
        {
            problems.Add("BUNDLE_29");
        }
        // BUNDLE_30
        if (Convert.ToDecimal(bundle.Score ?? 0) > 25m)
        {
            problems.Add("BUNDLE_30");
        }
        return problems;
    }
}
