using DocumentsOps.Domain;
using DocumentsOps.Services;
using Microsoft.AspNetCore.Mvc;

namespace DocumentsOps.Controllers;

[ApiController]
[Route("v1/retention-rules")]
public class RetentionRuleController : ControllerBase
{
    private readonly RetentionRuleService _service = new();

    [HttpPost]
    public IActionResult Create(RetentionRule retentionRule)
    {
        var problems = _service.Validate(retentionRule);
        return problems.Count == 0 ? Created($"/v1/{v}s/{retentionRule.Id}", retentionRule) : UnprocessableEntity(problems);
    }
}
