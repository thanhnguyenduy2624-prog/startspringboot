package com.start.crud.core.domain.product;

import com.start.crud.app.dto.products.ProductRequest;
import reactor.core.publisher.Mono;

public interface ProductService {
    Mono<Void> create(ProductRequest request);
}
