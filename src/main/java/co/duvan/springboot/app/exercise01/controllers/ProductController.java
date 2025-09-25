package co.duvan.springboot.app.exercise01.controllers;

import co.duvan.springboot.app.exercise01.models.Product;
import co.duvan.springboot.app.exercise01.services.ProductServcices;
import com.mongodb.internal.connection.Server;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Component
public class ProductController {

    //* Vars
    private final ProductServcices services;

    //* Constructor
    public ProductController(ProductServcices servcices) {
        this.services = servcices;
    }

    //* Methods

    public Mono<ServerResponse> list(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(services.findAll(), Product.class);
    }

    public Mono<ServerResponse> details(ServerRequest request) {

        String id = request.pathVariable("id");

        return services.findById(id).flatMap(product ->
                ServerResponse.ok().contentType(MediaType.APPLICATION_JSON).body(Mono.just(product), Product.class)
                        .switchIfEmpty(ServerResponse.notFound().build()));

        //return ServerResponse.ok()
        //.contentType(MediaType.APPLICATION_JSON)
        //.bodyValue(servcices.findById(id));

    }

    public Mono<ServerResponse> create(ServerRequest request) {

        Mono<Product> product = request.bodyToMono(Product.class);

        return product.flatMap(prod -> {

            prod.setCreateAt(LocalDateTime.now());

            //return services.save(prod).flatMap(prod1 -> ServerResponse.status(HttpStatus.CREATED).bodyValue(prod1));
            return services.save(prod);

        }).flatMap(prod1 -> ServerResponse.status(HttpStatus.CREATED).bodyValue(prod1));

    }

    public Mono<ServerResponse> update(ServerRequest request) {

        Mono<Product> productMono = request.bodyToMono(Product.class);
        String id = request.pathVariable("id");

        return productMono.flatMap(product -> services.findById(id))
                .zipWith(productMono, (db, req) -> {
                    db.setName(req.getName());
                    db.setPrice(req.getPrice());
                    db.setCategory(req.getCategory());
                    return db;
                }).flatMap(prod -> ServerResponse.ok().body(services.save(prod), Product.class)
                        .switchIfEmpty(ServerResponse.notFound().build()));

    }

    public Mono<ServerResponse> remove(ServerRequest request) {

        String id = request.pathVariable("id");
        Mono<Product> productMono = services.findById(id);

        return productMono.flatMap(product -> ServerResponse.status(HttpStatus.NO_CONTENT)
                        .body(services.deleteById(id), Void.class))
                .switchIfEmpty(ServerResponse.notFound().build());

    }

}
