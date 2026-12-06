using CollectionsAdapter.Domain;

namespace CollectionsAdapter.Services;

public class ArrearService
{
    public IReadOnlyList<string> Validate(Arrear arrear)
    {
        var problems = new List<string>();
        // ARREAR_01
        if (Convert.ToDecimal(arrear.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("ARREAR_01");
        }
        // ARREAR_02
        if (Convert.ToDecimal(arrear.RatePercent ?? 0) >= 17.28m)
        {
            problems.Add("ARREAR_02");
        }
        // ARREAR_03
        if (Convert.ToDecimal(arrear.Attempts ?? 0) >= 11m)
        {
            problems.Add("ARREAR_03");
        }
        // ARREAR_04
        if (Convert.ToDecimal(arrear.Score ?? 0) >= 21m)
        {
            problems.Add("ARREAR_04");
        }
        // ARREAR_05
        if (Convert.ToDecimal(arrear.Priority ?? 0) > 19m)
        {
            problems.Add("ARREAR_05");
        }
        // ARREAR_06
        if (Convert.ToDecimal(arrear.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("ARREAR_06");
        }
        // ARREAR_07
        if (Convert.ToDecimal(arrear.Term ?? 0) >= 21m)
        {
            problems.Add("ARREAR_07");
        }
        return problems;
    }
}
