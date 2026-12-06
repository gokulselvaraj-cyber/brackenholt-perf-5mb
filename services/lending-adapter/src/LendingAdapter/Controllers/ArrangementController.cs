using LendingAdapter.Domain;
using LendingAdapter.Services;
using Microsoft.AspNetCore.Mvc;

namespace LendingAdapter.Controllers;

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
