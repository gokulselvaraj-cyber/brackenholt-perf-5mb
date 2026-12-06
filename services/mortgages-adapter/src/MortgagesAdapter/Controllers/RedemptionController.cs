using MortgagesAdapter.Domain;
using MortgagesAdapter.Services;
using Microsoft.AspNetCore.Mvc;

namespace MortgagesAdapter.Controllers;

[ApiController]
[Route("v1/redemptions")]
public class RedemptionController : ControllerBase
{
    private readonly RedemptionService _service = new();

    [HttpPost]
    public IActionResult Create(Redemption redemption)
    {
        var problems = _service.Validate(redemption);
        return problems.Count == 0 ? Created($"/v1/{v}s/{redemption.Id}", redemption) : UnprocessableEntity(problems);
    }
}
