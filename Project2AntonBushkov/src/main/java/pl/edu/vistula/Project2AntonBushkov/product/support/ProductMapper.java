package pl.edu.vistula.Project2AntonBushkov.product.support;

import org.springframework.stereotype.Component;
import pl.edu.vistula.Project2AntonBushkov.product.api.request.ProductRequest;
import pl.edu.vistula.Project2AntonBushkov.product.api.request.UpdateProductRequest;
import pl.edu.vistula.Project2AntonBushkov.product.api.response.ProductResponse;
import pl.edu.vistula.Project2AntonBushkov.product.domain.Product;

@Component
public class ProductMapper {

    public Product toProduct(ProductRequest request) {
        return new Product(request.getName());
    }

    public void updateProduct(Product product, UpdateProductRequest request) {
        product.setName(request.getName());
    }

    public ProductResponse toResponse(Product product) {
        return new ProductResponse(product.getId(), product.getName());
    }
}
