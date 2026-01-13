package pl.vistula.edu.task2restapi.product.service;

import org.springframework.stereotype.Service;
import pl.vistula.edu.task2restapi.product.domain.Product;
import pl.vistula.edu.task2restapi.product.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return repository.findById(id);
    }

    public Product createProduct(Product product) {
        return repository.save(product);
    }

    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }

    public Product updateProduct(Long id, Product productData) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setName(productData.getName());
                    existing.setPrice(productData.getPrice());
                    return repository.save(existing);
                })
                .orElse(null);
    }

}

