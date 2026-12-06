using OnboardingCore.Domain;
using OnboardingCore.Services;
using Microsoft.AspNetCore.Mvc;

namespace OnboardingCore.Controllers;

[ApiController]
[Route("v1/identity-checks")]
public class IdentityCheckController : ControllerBase
{
    private readonly IdentityCheckService _service = new();

    [HttpPost]
    public IActionResult Create(IdentityCheck identityCheck)
    {
        var problems = _service.Validate(identityCheck);
        return problems.Count == 0 ? Created($"/v1/{v}s/{identityCheck.Id}", identityCheck) : UnprocessableEntity(problems);
    }
}
