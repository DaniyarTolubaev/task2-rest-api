package pl.vistula.edu.task2restapi.product.api;

import org.springframework.web.bind.annotation.*;
import pl.vistula.edu.task2restapi.product.api.request.ProductRequest;
import pl.vistula.edu.task2restapi.product.api.response.ProductResponse;
import pl.vistula.edu.task2restapi.product.domain.Product;
import pl.vistula.edu.task2restapi.product.service.ProductService;
import pl.vistula.edu.task2restapi.product.support.ProductMapper;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;
    private final ProductMapper mapper;

    public ProductController(ProductService service, ProductMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }


    @GetMapping
    public List<ProductResponse> getAllProducts() {
        return service.getAllProducts()
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }


    @GetMapping("/{id}")
    public ProductResponse getProductById(@PathVariable Long id) {
        return service.getProductById(id)
                .map(mapper::toResponse)
                .orElse(null);
    }


    @PostMapping
    public ProductResponse createProduct(@RequestBody ProductRequest request) {
        Product product = mapper.toProduct(request);
        Product saved = service.createProduct(product);
        return mapper.toResponse(saved);
    }


    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
    }

    @PutMapping("/{id}")
    public ProductResponse updateProduct(
            @PathVariable Long id,
            @RequestBody ProductRequest request
    ) {
        Product product = mapper.toProduct(request);
        Product updated = service.updateProduct(id, product);

        if (updated == null) {
            return null;
        }

        return mapper.toResponse(updated);
    }

}
