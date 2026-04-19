package com.start.crud.app.controller.product;


import com.start.crud.app.dto.products.ProductRequest;
import com.start.crud.core.domain.product.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import reactor.core.publisher.Mono;

@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;


    @GetMapping("/form")
    public Mono<String> productForm(Model model) {
        return Mono.just("product/form :: product_form");
    }

    @PostMapping("/create")
    public Mono<Void> create(@RequestBody ProductRequest request) {
        return productService.create(request);
    }
}
