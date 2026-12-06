using MortgagesAdapter.Domain;
using MortgagesAdapter.Services;
using Microsoft.AspNetCore.Mvc;

namespace MortgagesAdapter.Controllers;

[ApiController]
[Route("v1/mortgage-cases")]
public class MortgageCaseController : ControllerBase
{
    private readonly MortgageCaseService _service = new();

    [HttpPost]
    public IActionResult Create(MortgageCase mortgageCase)
    {
        var problems = _service.Validate(mortgageCase);
        return problems.Count == 0 ? Created($"/v1/{v}s/{mortgageCase.Id}", mortgageCase) : UnprocessableEntity(problems);
    }
}
