package co.duvan.springboot.app.exercise01;

import co.duvan.springboot.app.exercise01.controllers.ProductController;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterFunctionsConfig {

    @Bean
    public RouterFunction<ServerResponse> routes(ProductController controller) {

        return route(GET("/products"), controller::list)
                .andRoute(GET("/products/{id}"), controller::details)
                .andRoute(POST("/products"), controller::create)
                .andRoute(PUT("/products/{id}"), controller::update)
                .andRoute(DELETE("/products/{id}"), controller::remove);


    }

}
