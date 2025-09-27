package co.duvan.springboot.app.exercise01;

import co.duvan.springboot.app.exercise01.models.Category;
import co.duvan.springboot.app.exercise01.models.Product;
import co.duvan.springboot.app.exercise01.services.ProductServcices;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import reactor.core.publisher.Flux;

import java.time.LocalDateTime;

@SpringBootApplication
public class Exercise01Application implements CommandLineRunner {

    //* Vars
    private final ProductServcices servcice;
    private final ReactiveMongoTemplate template;

    //* Constructor
    public Exercise01Application(ProductServcices servcice, ReactiveMongoTemplate template) {
        this.servcice = servcice;
        this.template = template;
    }

    //* Methods
    public static void main(String[] args) {
        SpringApplication.run(Exercise01Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        this.template.dropCollection("products");
        this.template.dropCollection("categories");

        Category electronic = new Category("Electronico");
        Category sport = new Category("Deporte");
        Category computing = new Category("Computacion");
        Category furniture = new Category("Muebles");

        Flux.just(electronic, sport, computing, furniture)
                .flatMap(serv -> this.servcice.saveCategory(serv))
                .doOnNext(category -> System.out.println("Categoria creada: " + category.getName()))
                .thenMany(
                        Flux.just(
                                        new Product("Tv SonY", 345.56, electronic),
                                        new Product("SonY Camara", 567.99, computing),
                                        new Product("Mac A1706", 98.88, computing),
                                        new Product("Bicicleta Chimano", 120.89, sport),
                                        new Product("Mac A1706", 250.67, computing),
                                        new Product("Mueble mica 3 cajones", 120.45, furniture)
                                )
                                .flatMap(product -> {

                                    product.setCreateAt(LocalDateTime.now());
                                    return servcice.save(product);

                                })
                ).subscribe(prod -> System.out.println("Product creado: " + prod));

    }

}
