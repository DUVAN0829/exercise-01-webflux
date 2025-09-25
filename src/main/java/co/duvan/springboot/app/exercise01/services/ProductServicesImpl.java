package co.duvan.springboot.app.exercise01.services;

import co.duvan.springboot.app.exercise01.models.Category;
import co.duvan.springboot.app.exercise01.models.Product;
import co.duvan.springboot.app.exercise01.respositories.CategoryRepository;
import co.duvan.springboot.app.exercise01.respositories.ProductRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ProductServicesImpl implements ProductServcices {

    //* Vars
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    //* Constructor
    public ProductServicesImpl(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    //* Methods
    @Override
    public Flux<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Mono<Product> findById(String id) {
        return productRepository.findById(id);
    }

    @Override
    public Mono<Product> save(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Mono<Void> deleteById(String id) {
        return productRepository.deleteById(id);
    }

    @Override
    public Mono<Category> saveCategory(Category category) {
        return categoryRepository.save(category);
    }

}
