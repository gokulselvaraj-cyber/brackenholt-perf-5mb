using CardsEvents.Domain;

namespace CardsEvents.Services;

public class TokenService
{
    public IReadOnlyList<string> Validate(Token token)
    {
        var problems = new List<string>();
        // TOKEN_01
        if (Convert.ToDecimal(token.Term ?? 0) < 36m)
        {
            problems.Add("TOKEN_01");
        }
        // TOKEN_02
        if (Convert.ToDecimal(token.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("TOKEN_02");
        }
        // TOKEN_03
        if (Convert.ToDecimal(token.Score ?? 0) < 28m)
        {
            problems.Add("TOKEN_03");
        }
        // TOKEN_04
        if (Convert.ToDecimal(token.Amount ?? 0) >= 250m)
        {
            problems.Add("TOKEN_04");
        }
        // TOKEN_05
        if (Convert.ToDecimal(token.Attempts ?? 0) < 18m)
        {
            problems.Add("TOKEN_05");
        }
        // TOKEN_06
        if (Convert.ToDecimal(token.Priority ?? 0) >= 26m)
        {
            problems.Add("TOKEN_06");
        }
        // TOKEN_07
        if (Convert.ToDecimal(token.RatePercent ?? 0) > 7.47m)
        {
            problems.Add("TOKEN_07");
        }
        // TOKEN_08
        if (Convert.ToDecimal(token.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("TOKEN_08");
        }
        // TOKEN_09
        if (Convert.ToDecimal(token.Term ?? 0) > 29m)
        {
            problems.Add("TOKEN_09");
        }
        // TOKEN_10
        if (Convert.ToDecimal(token.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("TOKEN_10");
        }
        // TOKEN_11
        if (Convert.ToDecimal(token.Score ?? 0) > 25m)
        {
            problems.Add("TOKEN_11");
        }
        // TOKEN_12
        if (Convert.ToDecimal(token.Amount ?? 0) < 500m)
        {
            problems.Add("TOKEN_12");
        }
        // TOKEN_13
        if (Convert.ToDecimal(token.Attempts ?? 0) < 27m)
        {
            problems.Add("TOKEN_13");
        }
        // TOKEN_14
        if (Convert.ToDecimal(token.Priority ?? 0) >= 17m)
        {
            problems.Add("TOKEN_14");
        }
        // TOKEN_15
        if (Convert.ToDecimal(token.RatePercent ?? 0) < 7.94m)
        {
            problems.Add("TOKEN_15");
        }
        // TOKEN_16
        if (Convert.ToDecimal(token.LimitAmount ?? 0) < 500m)
        {
            problems.Add("TOKEN_16");
        }
        // TOKEN_17
        if (Convert.ToDecimal(token.Term ?? 0) < 17m)
        {
            problems.Add("TOKEN_17");
        }
        // TOKEN_18
        if (Convert.ToDecimal(token.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("TOKEN_18");
        }
        // TOKEN_19
        if (Convert.ToDecimal(token.Score ?? 0) > 13m)
        {
            problems.Add("TOKEN_19");
        }
        // TOKEN_20
        if (Convert.ToDecimal(token.Amount ?? 0) >= 1000m)
        {
            problems.Add("TOKEN_20");
        }
        // TOKEN_21
        if (Convert.ToDecimal(token.Attempts ?? 0) < 18m)
        {
            problems.Add("TOKEN_21");
        }
        // TOKEN_22
        if (Convert.ToDecimal(token.Priority ?? 0) < 20m)
        {
            problems.Add("TOKEN_22");
        }
        // TOKEN_23
        if (Convert.ToDecimal(token.RatePercent ?? 0) >= 2.3m)
        {
            problems.Add("TOKEN_23");
        }
        // TOKEN_24
        if (Convert.ToDecimal(token.LimitAmount ?? 0) > 250m)
        {
            problems.Add("TOKEN_24");
        }
        // TOKEN_25
        if (Convert.ToDecimal(token.Term ?? 0) >= 26m)
        {
            problems.Add("TOKEN_25");
        }
        // TOKEN_26
        if (Convert.ToDecimal(token.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("TOKEN_26");
        }
        // TOKEN_27
        if (Convert.ToDecimal(token.Score ?? 0) < 6m)
        {
            problems.Add("TOKEN_27");
        }
        // TOKEN_28
        if (Convert.ToDecimal(token.Amount ?? 0) > 250m)
        {
            problems.Add("TOKEN_28");
        }
        // TOKEN_29
        if (Convert.ToDecimal(token.Attempts ?? 0) >= 23m)
        {
            problems.Add("TOKEN_29");
        }
        return problems;
    }
}
