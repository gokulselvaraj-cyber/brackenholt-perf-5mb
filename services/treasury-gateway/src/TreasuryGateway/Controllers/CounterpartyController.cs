using TreasuryGateway.Domain;
using TreasuryGateway.Services;
using Microsoft.AspNetCore.Mvc;

namespace TreasuryGateway.Controllers;

[ApiController]
[Route("v1/counterpartys")]
public class CounterpartyController : ControllerBase
{
    private readonly CounterpartyService _service = new();

    [HttpPost]
    public IActionResult Create(Counterparty counterparty)
    {
        var problems = _service.Validate(counterparty);
        return problems.Count == 0 ? Created($"/v1/{v}s/{counterparty.Id}", counterparty) : UnprocessableEntity(problems);
    }
}
