package com.saurav.reactive.repository;

import com.saurav.reactive.entity.Product;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface ProductRepository extends ReactiveCrudRepository<Product, String> {

    // Example of custom reactive query methods:

    // Find all products with price greater than given value
    Flux<Product> findByPriceGreaterThan(double price);

    // Find all products by name (exact match)
    Flux<Product> findByName(String name);

    // Find all products where qty is less than given value
    Flux<Product> findByQtyLessThan(int qty);


    Flux<Product> findByPriceBetween(double min, double max);
}
