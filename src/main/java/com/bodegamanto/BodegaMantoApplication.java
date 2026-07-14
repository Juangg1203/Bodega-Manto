package com.bodegamanto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class BodegaMantoApplication extends SpringBootServletInitializer {

    public static void main(String[] args) {
        SpringApplication.run(BodegaMantoApplication.class, args);
    }

    // Necesario para que el WAR también se pueda ejecutar de forma
    // autocontenida con "java -jar bodega-manto.war" (como se hará en Render)
    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(BodegaMantoApplication.class);
    }
}
