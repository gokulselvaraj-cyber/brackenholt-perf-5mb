using OnboardingCore.Domain;
using OnboardingCore.Services;
using Microsoft.AspNetCore.Mvc;

namespace OnboardingCore.Controllers;

[ApiController]
[Route("v1/invitations")]
public class InvitationController : ControllerBase
{
    private readonly InvitationService _service = new();

    [HttpPost]
    public IActionResult Create(Invitation invitation)
    {
        var problems = _service.Validate(invitation);
        return problems.Count == 0 ? Created($"/v1/{v}s/{invitation.Id}", invitation) : UnprocessableEntity(problems);
    }
}
