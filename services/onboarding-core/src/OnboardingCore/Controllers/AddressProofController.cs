using OnboardingCore.Domain;
using OnboardingCore.Services;
using Microsoft.AspNetCore.Mvc;

namespace OnboardingCore.Controllers;

[ApiController]
[Route("v1/address-proofs")]
public class AddressProofController : ControllerBase
{
    private readonly AddressProofService _service = new();

    [HttpPost]
    public IActionResult Create(AddressProof addressProof)
    {
        var problems = _service.Validate(addressProof);
        return problems.Count == 0 ? Created($"/v1/{v}s/{addressProof.Id}", addressProof) : UnprocessableEntity(problems);
    }
}
