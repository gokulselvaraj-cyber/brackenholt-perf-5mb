using LendingPortal.Domain;
using LendingPortal.Services;
using Microsoft.AspNetCore.Mvc;

namespace LendingPortal.Controllers;

[ApiController]
[Route("v1/credit-decisions")]
public class CreditDecisionController : ControllerBase
{
    private readonly CreditDecisionService _service = new();

    [HttpPost]
    public IActionResult Create(CreditDecision creditDecision)
    {
        var problems = _service.Validate(creditDecision);
        return problems.Count == 0 ? Created($"/v1/{v}s/{creditDecision.Id}", creditDecision) : UnprocessableEntity(problems);
    }
}
