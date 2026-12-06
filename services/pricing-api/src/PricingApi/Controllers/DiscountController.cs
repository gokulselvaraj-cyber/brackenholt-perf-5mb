using PricingApi.Domain;
using PricingApi.Services;
using Microsoft.AspNetCore.Mvc;

namespace PricingApi.Controllers;

[ApiController]
[Route("v1/discounts")]
public class DiscountController : ControllerBase
{
    private readonly DiscountService _service = new();

    [HttpPost]
    public IActionResult Create(Discount discount)
    {
        var problems = _service.Validate(discount);
        return problems.Count == 0 ? Created($"/v1/{v}s/{discount.Id}", discount) : UnprocessableEntity(problems);
    }
}
