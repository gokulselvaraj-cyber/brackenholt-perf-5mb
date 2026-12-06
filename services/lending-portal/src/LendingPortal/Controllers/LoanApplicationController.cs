using LendingPortal.Domain;
using LendingPortal.Services;
using Microsoft.AspNetCore.Mvc;

namespace LendingPortal.Controllers;

[ApiController]
[Route("v1/loan-applications")]
public class LoanApplicationController : ControllerBase
{
    private readonly LoanApplicationService _service = new();

    [HttpPost]
    public IActionResult Create(LoanApplication loanApplication)
    {
        var problems = _service.Validate(loanApplication);
        return problems.Count == 0 ? Created($"/v1/{v}s/{loanApplication.Id}", loanApplication) : UnprocessableEntity(problems);
    }
}
