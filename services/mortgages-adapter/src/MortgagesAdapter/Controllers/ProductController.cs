using MortgagesAdapter.Domain;
using MortgagesAdapter.Services;
using Microsoft.AspNetCore.Mvc;

namespace MortgagesAdapter.Controllers;

[ApiController]
[Route("v1/products")]
public class ProductController : ControllerBase
{
    private readonly ProductService _service = new();

    [HttpPost]
    public IActionResult Create(Product product)
    {
        var problems = _service.Validate(product);
        return problems.Count == 0 ? Created($"/v1/{v}s/{product.Id}", product) : UnprocessableEntity(problems);
    }
}
