package co.duvan.springboot.app.exercise01.respositories;

import co.duvan.springboot.app.exercise01.models.Product;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface ProductRepository extends ReactiveMongoRepository<Product, String> {


}
