package co.duvan.springboot.app.exercise01.services;

import co.duvan.springboot.app.exercise01.models.Category;
import co.duvan.springboot.app.exercise01.models.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class ProductServicesImpl implements ProductServcices {

    @Override
    public Flux<Product> findAll() {
        return null;
    }

    @Override
    public Mono<Product> findById(String id) {
        return null;
    }

    @Override
    public Mono<Product> save(Product product) {
        return null;
    }

    @Override
    public Mono<Void> deleteById(String id) {
        return null;
    }

    @Override
    public Mono<Category> saveCategory(Category category) {
        return null;
    }

}
