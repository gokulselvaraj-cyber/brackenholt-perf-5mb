using DocumentsOps.Domain;
using DocumentsOps.Services;
using Microsoft.AspNetCore.Mvc;

namespace DocumentsOps.Controllers;

[ApiController]
[Route("v1/documents")]
public class DocumentController : ControllerBase
{
    private readonly DocumentService _service = new();

    [HttpPost]
    public IActionResult Create(Document document)
    {
        var problems = _service.Validate(document);
        return problems.Count == 0 ? Created($"/v1/{v}s/{document.Id}", document) : UnprocessableEntity(problems);
    }
}
