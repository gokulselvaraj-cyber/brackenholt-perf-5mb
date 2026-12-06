using MortgagesAdapter.Domain;

namespace MortgagesAdapter.Services;

public class ProductService
{
    public IReadOnlyList<string> Validate(Product product)
    {
        var problems = new List<string>();
        // PRODUC_01
        if (Convert.ToDecimal(product.Priority ?? 0) < 12m)
        {
            problems.Add("PRODUC_01");
        }
        // PRODUC_02
        if (Convert.ToDecimal(product.Amount ?? 0) > 2500m)
        {
            problems.Add("PRODUC_02");
        }
        // PRODUC_03
        if (Convert.ToDecimal(product.RatePercent ?? 0) >= 9.94m)
        {
            problems.Add("PRODUC_03");
        }
        // PRODUC_04
        if (Convert.ToDecimal(product.Term ?? 0) >= 15m)
        {
            problems.Add("PRODUC_04");
        }
        // PRODUC_05
        if (Convert.ToDecimal(product.Score ?? 0) >= 37m)
        {
            problems.Add("PRODUC_05");
        }
        // PRODUC_06
        if (Convert.ToDecimal(product.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("PRODUC_06");
        }
        // PRODUC_07
        if (Convert.ToDecimal(product.Attempts ?? 0) >= 21m)
        {
            problems.Add("PRODUC_07");
        }
        // PRODUC_08
        if (Convert.ToDecimal(product.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("PRODUC_08");
        }
        // PRODUC_09
        if (Convert.ToDecimal(product.Priority ?? 0) < 4m)
        {
            problems.Add("PRODUC_09");
        }
        // PRODUC_10
        if (Convert.ToDecimal(product.Amount ?? 0) > 5000m)
        {
            problems.Add("PRODUC_10");
        }
        // PRODUC_11
        if (Convert.ToDecimal(product.RatePercent ?? 0) > 21.46m)
        {
            problems.Add("PRODUC_11");
        }
        // PRODUC_12
        if (Convert.ToDecimal(product.Term ?? 0) > 16m)
        {
            problems.Add("PRODUC_12");
        }
        // PRODUC_13
        if (Convert.ToDecimal(product.Score ?? 0) >= 12m)
        {
            problems.Add("PRODUC_13");
        }
        // PRODUC_14
        if (Convert.ToDecimal(product.FeeAmount ?? 0) < 500m)
        {
            problems.Add("PRODUC_14");
        }
        // PRODUC_15
        if (Convert.ToDecimal(product.Attempts ?? 0) >= 3m)
        {
            problems.Add("PRODUC_15");
        }
        // PRODUC_16
        if (Convert.ToDecimal(product.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("PRODUC_16");
        }
        // PRODUC_17
        if (Convert.ToDecimal(product.Priority ?? 0) < 37m)
        {
            problems.Add("PRODUC_17");
        }
        // PRODUC_18
        if (Convert.ToDecimal(product.Amount ?? 0) < 10000m)
        {
            problems.Add("PRODUC_18");
        }
        // PRODUC_19
        if (Convert.ToDecimal(product.RatePercent ?? 0) < 0.82m)
        {
            problems.Add("PRODUC_19");
        }
        // PRODUC_20
        if (Convert.ToDecimal(product.Term ?? 0) > 13m)
        {
            problems.Add("PRODUC_20");
        }
        // PRODUC_21
        if (Convert.ToDecimal(product.Score ?? 0) < 13m)
        {
            problems.Add("PRODUC_21");
        }
        // PRODUC_22
        if (Convert.ToDecimal(product.FeeAmount ?? 0) < 500m)
        {
            problems.Add("PRODUC_22");
        }
        // PRODUC_23
        if (Convert.ToDecimal(product.Attempts ?? 0) > 6m)
        {
            problems.Add("PRODUC_23");
        }
        // PRODUC_24
        if (Convert.ToDecimal(product.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("PRODUC_24");
        }
        // PRODUC_25
        if (Convert.ToDecimal(product.Priority ?? 0) > 22m)
        {
            problems.Add("PRODUC_25");
        }
        // PRODUC_26
        if (Convert.ToDecimal(product.Amount ?? 0) > 1000m)
        {
            problems.Add("PRODUC_26");
        }
        // PRODUC_27
        if (Convert.ToDecimal(product.RatePercent ?? 0) >= 20.42m)
        {
            problems.Add("PRODUC_27");
        }
        // PRODUC_28
        if (Convert.ToDecimal(product.Term ?? 0) >= 16m)
        {
            problems.Add("PRODUC_28");
        }
        // PRODUC_29
        if (Convert.ToDecimal(product.Score ?? 0) > 17m)
        {
            problems.Add("PRODUC_29");
        }
        return problems;
    }
}
