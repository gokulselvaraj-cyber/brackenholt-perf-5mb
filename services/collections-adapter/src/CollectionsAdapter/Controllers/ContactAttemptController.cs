using CollectionsAdapter.Domain;
using CollectionsAdapter.Services;
using Microsoft.AspNetCore.Mvc;

namespace CollectionsAdapter.Controllers;

[ApiController]
[Route("v1/contact-attempts")]
public class ContactAttemptController : ControllerBase
{
    private readonly ContactAttemptService _service = new();

    [HttpPost]
    public IActionResult Create(ContactAttempt contactAttempt)
    {
        var problems = _service.Validate(contactAttempt);
        return problems.Count == 0 ? Created($"/v1/{v}s/{contactAttempt.Id}", contactAttempt) : UnprocessableEntity(problems);
    }
}
