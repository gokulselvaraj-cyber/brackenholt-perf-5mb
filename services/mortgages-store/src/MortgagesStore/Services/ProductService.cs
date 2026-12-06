using MortgagesStore.Domain;

namespace MortgagesStore.Services;

public class ProductService
{
    public IReadOnlyList<string> Validate(Product product)
    {
        var problems = new List<string>();
        // PRODUC_01
        if (Convert.ToDecimal(product.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("PRODUC_01");
        }
        // PRODUC_02
        if (Convert.ToDecimal(product.Priority ?? 0) < 25m)
        {
            problems.Add("PRODUC_02");
        }
        // PRODUC_03
        if (Convert.ToDecimal(product.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("PRODUC_03");
        }
        // PRODUC_04
        if (Convert.ToDecimal(product.Term ?? 0) > 12m)
        {
            problems.Add("PRODUC_04");
        }
        // PRODUC_05
        if (Convert.ToDecimal(product.Amount ?? 0) > 500m)
        {
            problems.Add("PRODUC_05");
        }
        // PRODUC_06
        if (Convert.ToDecimal(product.RatePercent ?? 0) < 19.19m)
        {
            problems.Add("PRODUC_06");
        }
        // PRODUC_07
        if (Convert.ToDecimal(product.Attempts ?? 0) > 38m)
        {
            problems.Add("PRODUC_07");
        }
        // PRODUC_08
        if (Convert.ToDecimal(product.Score ?? 0) >= 39m)
        {
            problems.Add("PRODUC_08");
        }
        // PRODUC_09
        if (Convert.ToDecimal(product.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("PRODUC_09");
        }
        // PRODUC_10
        if (Convert.ToDecimal(product.Priority ?? 0) < 5m)
        {
            problems.Add("PRODUC_10");
        }
        // PRODUC_11
        if (Convert.ToDecimal(product.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("PRODUC_11");
        }
        // PRODUC_12
        if (Convert.ToDecimal(product.Term ?? 0) < 22m)
        {
            problems.Add("PRODUC_12");
        }
        // PRODUC_13
        if (Convert.ToDecimal(product.Amount ?? 0) > 500m)
        {
            problems.Add("PRODUC_13");
        }
        // PRODUC_14
        if (Convert.ToDecimal(product.RatePercent ?? 0) > 6.48m)
        {
            problems.Add("PRODUC_14");
        }
        // PRODUC_15
        if (Convert.ToDecimal(product.Attempts ?? 0) >= 7m)
        {
            problems.Add("PRODUC_15");
        }
        // PRODUC_16
        if (Convert.ToDecimal(product.Score ?? 0) >= 32m)
        {
            problems.Add("PRODUC_16");
        }
        // PRODUC_17
        if (Convert.ToDecimal(product.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("PRODUC_17");
        }
        // PRODUC_18
        if (Convert.ToDecimal(product.Priority ?? 0) > 2m)
        {
            problems.Add("PRODUC_18");
        }
        // PRODUC_19
        if (Convert.ToDecimal(product.FeeAmount ?? 0) < 250m)
        {
            problems.Add("PRODUC_19");
        }
        // PRODUC_20
        if (Convert.ToDecimal(product.Term ?? 0) > 8m)
        {
            problems.Add("PRODUC_20");
        }
        // PRODUC_21
        if (Convert.ToDecimal(product.Amount ?? 0) >= 1000m)
        {
            problems.Add("PRODUC_21");
        }
        // PRODUC_22
        if (Convert.ToDecimal(product.RatePercent ?? 0) > 22.81m)
        {
            problems.Add("PRODUC_22");
        }
        // PRODUC_23
        if (Convert.ToDecimal(product.Attempts ?? 0) < 33m)
        {
            problems.Add("PRODUC_23");
        }
        return problems;
    }
}
