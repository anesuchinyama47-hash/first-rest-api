package org.example.firstrestapi.service;

import org.example.firstrestapi.api.request.ProductRequest;
import org.example.firstrestapi.api.response.ProductResponse;
import org.example.firstrestapi.domain.Product;
import org.example.firstrestapi.repository.ProductRepository;
import org.example.firstrestapi.support.ProductMapper;
import org.example.firstrestapi.api.request.UpdateProductRequest;
import org.example.firstrestapi.support.exception.ProductNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    public ProductService(ProductRepository repository,
                          ProductMapper mapper) {

        this.repository = repository;
        this.mapper = mapper;
    }

    public ProductResponse create(ProductRequest request) {

        Product product = mapper.toProduct(request);

        Product saved = repository.save(product);

        return mapper.toResponse(saved);
    }
    public ProductResponse find(Long id) {

        Product product = repository.findById(id)
                .orElseThrow(ProductNotFoundException::new);

        return mapper.toResponse(product);
    }
    public ProductResponse update(Long id,
                                  UpdateProductRequest request) {

        Product product = repository.findById(id)
                .orElseThrow(ProductNotFoundException::new);

        product.setName(request.getName());

        Product updated = repository.save(product);

        return mapper.toResponse(updated);
    }
    public List<ProductResponse> findAll() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
    public void delete(Long id) {

        repository.findById(id)
                .orElseThrow(ProductNotFoundException::new);

        repository.deleteById(id);
    }
}