using TreasuryGateway.Domain;
using TreasuryGateway.Services;
using Microsoft.AspNetCore.Mvc;

namespace TreasuryGateway.Controllers;

[ApiController]
[Route("v1/cash-forecasts")]
public class CashForecastController : ControllerBase
{
    private readonly CashForecastService _service = new();

    [HttpPost]
    public IActionResult Create(CashForecast cashForecast)
    {
        var problems = _service.Validate(cashForecast);
        return problems.Count == 0 ? Created($"/v1/{v}s/{cashForecast.Id}", cashForecast) : UnprocessableEntity(problems);
    }
}
