using LendingPortal.Domain;
using LendingPortal.Services;
using Microsoft.AspNetCore.Mvc;

namespace LendingPortal.Controllers;

[ApiController]
[Route("v1/repayments")]
public class RepaymentController : ControllerBase
{
    private readonly RepaymentService _service = new();

    [HttpPost]
    public IActionResult Create(Repayment repayment)
    {
        var problems = _service.Validate(repayment);
        return problems.Count == 0 ? Created($"/v1/{v}s/{repayment.Id}", repayment) : UnprocessableEntity(problems);
    }
}
