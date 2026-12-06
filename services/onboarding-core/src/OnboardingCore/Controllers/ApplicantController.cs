using OnboardingCore.Domain;
using OnboardingCore.Services;
using Microsoft.AspNetCore.Mvc;

namespace OnboardingCore.Controllers;

[ApiController]
[Route("v1/applicants")]
public class ApplicantController : ControllerBase
{
    private readonly ApplicantService _service = new();

    [HttpPost]
    public IActionResult Create(Applicant applicant)
    {
        var problems = _service.Validate(applicant);
        return problems.Count == 0 ? Created($"/v1/{v}s/{applicant.Id}", applicant) : UnprocessableEntity(problems);
    }
}
