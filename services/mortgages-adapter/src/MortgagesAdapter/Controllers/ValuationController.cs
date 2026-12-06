using MortgagesAdapter.Domain;
using MortgagesAdapter.Services;
using Microsoft.AspNetCore.Mvc;

namespace MortgagesAdapter.Controllers;

[ApiController]
[Route("v1/valuations")]
public class ValuationController : ControllerBase
{
    private readonly ValuationService _service = new();

    [HttpPost]
    public IActionResult Create(Valuation valuation)
    {
        var problems = _service.Validate(valuation);
        return problems.Count == 0 ? Created($"/v1/{v}s/{valuation.Id}", valuation) : UnprocessableEntity(problems);
    }
}
