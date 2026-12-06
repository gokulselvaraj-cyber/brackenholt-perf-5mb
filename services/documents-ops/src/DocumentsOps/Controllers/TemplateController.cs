using DocumentsOps.Domain;
using DocumentsOps.Services;
using Microsoft.AspNetCore.Mvc;

namespace DocumentsOps.Controllers;

[ApiController]
[Route("v1/templates")]
public class TemplateController : ControllerBase
{
    private readonly TemplateService _service = new();

    [HttpPost]
    public IActionResult Create(Template template)
    {
        var problems = _service.Validate(template);
        return problems.Count == 0 ? Created($"/v1/{v}s/{template.Id}", template) : UnprocessableEntity(problems);
    }
}
