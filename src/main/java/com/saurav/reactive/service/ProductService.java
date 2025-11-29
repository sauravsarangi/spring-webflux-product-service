package com.saurav.reactive.service;

import com.saurav.reactive.dto.ProductDto;
import com.saurav.reactive.entity.Product;
import com.saurav.reactive.mapper.ProductMapper;
import com.saurav.reactive.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;



    public Flux<ProductDto> getAllProducts(){
        return repository.findAll().map(mapper::toDto);
    }

    public Mono<ProductDto> getProductById(String id){
        return repository.findById(id).map(mapper::toDto);
    }

    public Flux<ProductDto> getProductInRange(double min, double max){
        return repository.findByPriceBetween(min,max).map(mapper::toDto);
    }

    public Mono<ProductDto> saveProduct(Mono<ProductDto> productDtoMono){
        return productDtoMono.map(mapper::toEntity)
                .doOnNext(p -> System.out.println("About to save: " + p))
                .map(Product::markNew)
                .flatMap(repository::save)
                .map(mapper::toDto);
    }

    public Mono<ProductDto> updateProduct(Mono<ProductDto> productDtoMono, String id){
        return repository.findById(id)
                .flatMap(product -> productDtoMono.map(mapper::toEntity))
                .doOnNext(e->e.setId(id))
                .flatMap(repository::save)
                .map(mapper::toDto);
    }

    public Mono<ProductDto> updateProductBetter(Mono<ProductDto> productDtoMono, String id){
        return repository.findById(id)  //gives me a Product
                .flatMap(product -> {
                    return productDtoMono.map(requestDto ->{
                        product.setName(requestDto.getName());
                        product.setQty(requestDto.getQty());
                        product.setPrice(requestDto.getPrice());
                        return product;
                    });
                })
                .flatMap(repository::save)
                .map(mapper::toDto);
    }

    public Mono<Void> deleteProduct(String id){
        return repository.deleteById(id);
    }

}
