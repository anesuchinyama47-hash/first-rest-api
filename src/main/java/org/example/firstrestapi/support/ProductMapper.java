package org.example.firstrestapi.support;

import org.example.firstrestapi.api.request.ProductRequest;
import org.example.firstrestapi.api.response.ProductResponse;
import org.example.firstrestapi.domain.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public Product toProduct(ProductRequest request) {

        Product product = new Product();

        product.setName(request.getName());

        return product;
    }

    public ProductResponse toResponse(Product product) {

        return new ProductResponse(
                product.getId(),
                product.getName()
        );
    }
}
