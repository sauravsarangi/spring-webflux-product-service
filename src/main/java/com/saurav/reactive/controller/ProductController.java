package com.saurav.reactive.controller;

import com.saurav.reactive.dto.ProductDto;
import com.saurav.reactive.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/products")
    public Flux<ProductDto> getAll() {
        return productService.getAllProducts();
    }

    @GetMapping("/product/{id}")
    public Mono<ProductDto> getProduct(@PathVariable String id){
        return productService.getProductById(id);
    }

    @GetMapping("/product/range/{min}/{max}")
    public Flux<ProductDto> getProductInRange(@PathVariable double min, @PathVariable double max){
        return productService.getProductInRange(min,max);
    }

    @PostMapping("/product/new")
    public Mono<ProductDto> saveNewProduct(@RequestBody Mono<ProductDto> productDtoMono) {
        Mono<ProductDto> loggedMono = productDtoMono
                .doOnNext(e -> System.out.println("In Controller: " + e));

        return productService.saveProduct(loggedMono);
    }

    @PutMapping("/product/update/{id}")
    public Mono<ProductDto> updateProduct(@RequestBody Mono<ProductDto> productDtoMono, @PathVariable String id){
        return productService.updateProductBetter(productDtoMono, id);
    }

    @DeleteMapping("product/delete/{id}")
    public Mono<Void> deleteProduct(@PathVariable String id){
        return productService.deleteProduct(id);
    }


}
