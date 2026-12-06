using PricingApi.Domain;
using PricingApi.Services;
using Microsoft.AspNetCore.Mvc;

namespace PricingApi.Controllers;

[ApiController]
[Route("v1/bundles")]
public class BundleController : ControllerBase
{
    private readonly BundleService _service = new();

    [HttpPost]
    public IActionResult Create(Bundle bundle)
    {
        var problems = _service.Validate(bundle);
        return problems.Count == 0 ? Created($"/v1/{v}s/{bundle.Id}", bundle) : UnprocessableEntity(problems);
    }
}
