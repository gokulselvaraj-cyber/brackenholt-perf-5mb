using FxAdmin.Domain;
using FxAdmin.Services;
using Microsoft.AspNetCore.Mvc;

namespace FxAdmin.Controllers;

[ApiController]
[Route("v1/fx-trades")]
public class FxTradeController : ControllerBase
{
    private readonly FxTradeService _service = new();

    [HttpPost]
    public IActionResult Create(FxTrade fxTrade)
    {
        var problems = _service.Validate(fxTrade);
        return problems.Count == 0 ? Created($"/v1/{v}s/{fxTrade.Id}", fxTrade) : UnprocessableEntity(problems);
    }
}
