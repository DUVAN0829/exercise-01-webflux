package co.duvan.springboot.app.exercise01.respositories;

import co.duvan.springboot.app.exercise01.models.Category;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface CategoryRepository extends ReactiveMongoRepository<Category, String> {
}
