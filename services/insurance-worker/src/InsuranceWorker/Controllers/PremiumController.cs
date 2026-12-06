using InsuranceWorker.Domain;
using InsuranceWorker.Services;
using Microsoft.AspNetCore.Mvc;

namespace InsuranceWorker.Controllers;

[ApiController]
[Route("v1/premiums")]
public class PremiumController : ControllerBase
{
    private readonly PremiumService _service = new();

    [HttpPost]
    public IActionResult Create(Premium premium)
    {
        var problems = _service.Validate(premium);
        return problems.Count == 0 ? Created($"/v1/{v}s/{premium.Id}", premium) : UnprocessableEntity(problems);
    }
}
