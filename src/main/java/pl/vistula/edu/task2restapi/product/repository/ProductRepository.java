package pl.vistula.edu.task2restapi.product.repository;

import org.springframework.stereotype.Repository;
import pl.vistula.edu.task2restapi.product.domain.Product;

import java.util.*;

@Repository
public class ProductRepository {

    private final Map<Long, Product> storage = new HashMap<>();
    private long currentId = 1;

    public ProductRepository() {
        save(new Product(null, "Laptop", 3500));
        save(new Product(null, "Phone", 2500));
    }

    public Product save(Product product) {
        if (product.getId() == null) {
            product.setId(currentId++);
        }
        storage.put(product.getId(), product);
        return product;
    }

    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public List<Product> findAll() {
        return new ArrayList<>(storage.values());
    }

    public void deleteById(Long id) {
        storage.remove(id);
    }
}

