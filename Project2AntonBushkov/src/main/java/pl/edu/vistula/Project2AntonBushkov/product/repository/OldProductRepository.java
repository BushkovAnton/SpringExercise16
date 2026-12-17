package pl.edu.vistula.Project2AntonBushkov.product.repository;

import pl.edu.vistula.Project2AntonBushkov.product.domain.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class OldProductRepository {

    private final Map<Long, Product> map = new HashMap<>();

    public Product save(Product product) {
        setId(product);
        map.put(product.getId(), product);
        return product;
    }

    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(map.get(id));
    }

    public List<Product> findAll() {
        return new ArrayList<>(map.values());
    }

    public void deleteById(Long id) {
        map.remove(id);
    }

    private void setId(Product product) {
        if (product.getId() == null) {
            long id = map.keySet().stream().mapToLong(Long::longValue).max().orElse(0L) + 1;
            product.setId(id);
        }
    }
}
