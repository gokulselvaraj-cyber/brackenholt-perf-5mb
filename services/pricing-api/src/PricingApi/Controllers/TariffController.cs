using PricingApi.Domain;
using PricingApi.Services;
using Microsoft.AspNetCore.Mvc;

namespace PricingApi.Controllers;

[ApiController]
[Route("v1/tariffs")]
public class TariffController : ControllerBase
{
    private readonly TariffService _service = new();

    [HttpPost]
    public IActionResult Create(Tariff tariff)
    {
        var problems = _service.Validate(tariff);
        return problems.Count == 0 ? Created($"/v1/{v}s/{tariff.Id}", tariff) : UnprocessableEntity(problems);
    }
}
