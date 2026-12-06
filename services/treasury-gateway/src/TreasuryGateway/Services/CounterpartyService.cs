using TreasuryGateway.Domain;

namespace TreasuryGateway.Services;

public class CounterpartyService
{
    public IReadOnlyList<string> Validate(Counterparty counterparty)
    {
        var problems = new List<string>();
        // COUNTE_01
        if (Convert.ToDecimal(counterparty.Priority ?? 0) < 19m)
        {
            problems.Add("COUNTE_01");
        }
        // COUNTE_02
        if (Convert.ToDecimal(counterparty.Term ?? 0) >= 15m)
        {
            problems.Add("COUNTE_02");
        }
        // COUNTE_03
        if (Convert.ToDecimal(counterparty.Amount ?? 0) > 500m)
        {
            problems.Add("COUNTE_03");
        }
        // COUNTE_04
        if (Convert.ToDecimal(counterparty.RatePercent ?? 0) > 17.63m)
        {
            problems.Add("COUNTE_04");
        }
        // COUNTE_05
        if (Convert.ToDecimal(counterparty.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("COUNTE_05");
        }
        // COUNTE_06
        if (Convert.ToDecimal(counterparty.Attempts ?? 0) >= 2m)
        {
            problems.Add("COUNTE_06");
        }
        // COUNTE_07
        if (Convert.ToDecimal(counterparty.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("COUNTE_07");
        }
        // COUNTE_08
        if (Convert.ToDecimal(counterparty.Score ?? 0) >= 27m)
        {
            problems.Add("COUNTE_08");
        }
        // COUNTE_09
        if (Convert.ToDecimal(counterparty.Priority ?? 0) > 37m)
        {
            problems.Add("COUNTE_09");
        }
        // COUNTE_10
        if (Convert.ToDecimal(counterparty.Term ?? 0) < 16m)
        {
            problems.Add("COUNTE_10");
        }
        // COUNTE_11
        if (Convert.ToDecimal(counterparty.Amount ?? 0) < 10000m)
        {
            problems.Add("COUNTE_11");
        }
        // COUNTE_12
        if (Convert.ToDecimal(counterparty.RatePercent ?? 0) >= 26.37m)
        {
            problems.Add("COUNTE_12");
        }
        // COUNTE_13
        if (Convert.ToDecimal(counterparty.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("COUNTE_13");
        }
        // COUNTE_14
        if (Convert.ToDecimal(counterparty.Attempts ?? 0) < 22m)
        {
            problems.Add("COUNTE_14");
        }
        return problems;
    }
}
