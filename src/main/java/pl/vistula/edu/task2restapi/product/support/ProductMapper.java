package pl.vistula.edu.task2restapi.product.support;

import org.springframework.stereotype.Component;
import pl.vistula.edu.task2restapi.product.api.request.ProductRequest;
import pl.vistula.edu.task2restapi.product.api.response.ProductResponse;
import pl.vistula.edu.task2restapi.product.domain.Product;

@Component
public class ProductMapper {

    public Product toProduct(ProductRequest request) {
        return new Product(null, request.getName(), request.getPrice());
    }

    public ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice()
        );
    }

    public Product updateProduct(Product product, ProductRequest request) {
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        return product;
    }

}

