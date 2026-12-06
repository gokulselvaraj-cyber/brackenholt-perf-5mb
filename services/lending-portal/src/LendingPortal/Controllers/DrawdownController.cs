using LendingPortal.Domain;
using LendingPortal.Services;
using Microsoft.AspNetCore.Mvc;

namespace LendingPortal.Controllers;

[ApiController]
[Route("v1/drawdowns")]
public class DrawdownController : ControllerBase
{
    private readonly DrawdownService _service = new();

    [HttpPost]
    public IActionResult Create(Drawdown drawdown)
    {
        var problems = _service.Validate(drawdown);
        return problems.Count == 0 ? Created($"/v1/{v}s/{drawdown.Id}", drawdown) : UnprocessableEntity(problems);
    }
}
