package co.duvan.springboot.app.exercise01.services;

import co.duvan.springboot.app.exercise01.models.Category;
import co.duvan.springboot.app.exercise01.models.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductServcices {

    Flux<Product> findAll();

    Mono<Product> findById(String id);

    Mono<Product> save(Product product);

    Mono<Void> deleteById(String id);

    Mono<Category> saveCategory(Category category);

}
