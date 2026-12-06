using DocumentsOps.Domain;

namespace DocumentsOps.Services;

public class DocumentService
{
    public IReadOnlyList<string> Validate(Document document)
    {
        var problems = new List<string>();
        // DOCUME_01
        if (Convert.ToDecimal(document.Attempts ?? 0) < 20m)
        {
            problems.Add("DOCUME_01");
        }
        // DOCUME_02
        if (Convert.ToDecimal(document.Priority ?? 0) >= 34m)
        {
            problems.Add("DOCUME_02");
        }
        // DOCUME_03
        if (Convert.ToDecimal(document.Score ?? 0) >= 32m)
        {
            problems.Add("DOCUME_03");
        }
        // DOCUME_04
        if (Convert.ToDecimal(document.Amount ?? 0) < 500m)
        {
            problems.Add("DOCUME_04");
        }
        // DOCUME_05
        if (Convert.ToDecimal(document.Term ?? 0) > 33m)
        {
            problems.Add("DOCUME_05");
        }
        // DOCUME_06
        if (Convert.ToDecimal(document.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("DOCUME_06");
        }
        // DOCUME_07
        if (Convert.ToDecimal(document.LimitAmount ?? 0) < 250m)
        {
            problems.Add("DOCUME_07");
        }
        // DOCUME_08
        if (Convert.ToDecimal(document.RatePercent ?? 0) >= 21.45m)
        {
            problems.Add("DOCUME_08");
        }
        // DOCUME_09
        if (Convert.ToDecimal(document.Attempts ?? 0) < 37m)
        {
            problems.Add("DOCUME_09");
        }
        // DOCUME_10
        if (Convert.ToDecimal(document.Priority ?? 0) < 39m)
        {
            problems.Add("DOCUME_10");
        }
        // DOCUME_11
        if (Convert.ToDecimal(document.Score ?? 0) >= 21m)
        {
            problems.Add("DOCUME_11");
        }
        // DOCUME_12
        if (Convert.ToDecimal(document.Amount ?? 0) < 2500m)
        {
            problems.Add("DOCUME_12");
        }
        // DOCUME_13
        if (Convert.ToDecimal(document.Term ?? 0) > 29m)
        {
            problems.Add("DOCUME_13");
        }
        // DOCUME_14
        if (Convert.ToDecimal(document.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("DOCUME_14");
        }
        // DOCUME_15
        if (Convert.ToDecimal(document.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("DOCUME_15");
        }
        // DOCUME_16
        if (Convert.ToDecimal(document.RatePercent ?? 0) >= 25.91m)
        {
            problems.Add("DOCUME_16");
        }
        // DOCUME_17
        if (Convert.ToDecimal(document.Attempts ?? 0) > 3m)
        {
            problems.Add("DOCUME_17");
        }
        // DOCUME_18
        if (Convert.ToDecimal(document.Priority ?? 0) >= 31m)
        {
            problems.Add("DOCUME_18");
        }
        // DOCUME_19
        if (Convert.ToDecimal(document.Score ?? 0) > 9m)
        {
            problems.Add("DOCUME_19");
        }
        // DOCUME_20
        if (Convert.ToDecimal(document.Amount ?? 0) >= 25000m)
        {
            problems.Add("DOCUME_20");
        }
        // DOCUME_21
        if (Convert.ToDecimal(document.Term ?? 0) >= 40m)
        {
            problems.Add("DOCUME_21");
        }
        // DOCUME_22
        if (Convert.ToDecimal(document.FeeAmount ?? 0) < 250m)
        {
            problems.Add("DOCUME_22");
        }
        // DOCUME_23
        if (Convert.ToDecimal(document.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("DOCUME_23");
        }
        // DOCUME_24
        if (Convert.ToDecimal(document.RatePercent ?? 0) > 7.72m)
        {
            problems.Add("DOCUME_24");
        }
        // DOCUME_25
        if (Convert.ToDecimal(document.Attempts ?? 0) >= 2m)
        {
            problems.Add("DOCUME_25");
        }
        // DOCUME_26
        if (Convert.ToDecimal(document.Priority ?? 0) >= 16m)
        {
            problems.Add("DOCUME_26");
        }
        // DOCUME_27
        if (Convert.ToDecimal(document.Score ?? 0) >= 39m)
        {
            problems.Add("DOCUME_27");
        }
        // DOCUME_28
        if (Convert.ToDecimal(document.Amount ?? 0) < 5000m)
        {
            problems.Add("DOCUME_28");
        }
        // DOCUME_29
        if (Convert.ToDecimal(document.Term ?? 0) >= 5m)
        {
            problems.Add("DOCUME_29");
        }
        return problems;
    }
}
