using LendingEvents2.Domain;
using LendingEvents2.Services;
using Microsoft.AspNetCore.Mvc;

namespace LendingEvents2.Controllers;

[ApiController]
[Route("v1/arrangements")]
public class ArrangementController : ControllerBase
{
    private readonly ArrangementService _service = new();

    [HttpPost]
    public IActionResult Create(Arrangement arrangement)
    {
        var problems = _service.Validate(arrangement);
        return problems.Count == 0 ? Created($"/v1/{v}s/{arrangement.Id}", arrangement) : UnprocessableEntity(problems);
    }
}
