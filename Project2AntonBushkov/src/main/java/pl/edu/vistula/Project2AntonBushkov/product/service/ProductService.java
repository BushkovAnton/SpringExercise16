package pl.edu.vistula.Project2AntonBushkov.product.service;

import org.springframework.stereotype.Service;
import pl.edu.vistula.Project2AntonBushkov.product.api.request.ProductRequest;
import pl.edu.vistula.Project2AntonBushkov.product.api.request.UpdateProductRequest;
import pl.edu.vistula.Project2AntonBushkov.product.api.response.ProductResponse;
import pl.edu.vistula.Project2AntonBushkov.product.domain.Product;
import pl.edu.vistula.Project2AntonBushkov.product.repository.ProductRepository;
import pl.edu.vistula.Project2AntonBushkov.product.support.ProductMapper;

import java.util.List;

import static pl.edu.vistula.Project2AntonBushkov.product.support.ProductExceptionSupplier.productNotFound;

@Service
public class ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    public ProductService(ProductRepository repository, ProductMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public ProductResponse create(ProductRequest request) {
        Product saved = repository.save(mapper.toProduct(request));
        return mapper.toResponse(saved);
    }

    public ProductResponse find(Long id) {
        return mapper.toResponse(getProductOrThrow(id));
    }

    public List<ProductResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public ProductResponse update(Long id, UpdateProductRequest request) {
        Product product = getProductOrThrow(id);
        mapper.updateProduct(product, request);
        return mapper.toResponse(repository.save(product));
    }

    public void delete(Long id) {
        Product product = getProductOrThrow(id);
        repository.delete(product);
    }

    private Product getProductOrThrow(Long id) {
        return repository.findById(id).orElseThrow(productNotFound(id));
    }
}
