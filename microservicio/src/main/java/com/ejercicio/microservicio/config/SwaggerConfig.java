package com.ejercicio.microservicio.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Value("${springdoc.swagger-ui.enabled:true}")
    private boolean swaggerEnabled;

    @Bean
    public OpenAPI customOpenAPI(
            @Value("${application.description}") String appDescription,
            @Value("${application.version}") String appVersion) {
        
        if (!swaggerEnabled) {
            return new OpenAPI();
        }
        
        return new OpenAPI()
                .servers(List.of(
                        new Server().url("http://localhost:8080").description("Servidor Local"),
                        new Server().url("https://api.midominio.com").description("Servidor de Producción")
                ))
                .info(new Info()
                        .title("User Management API")
                        .version(appVersion)
                        .description(appDescription)
                        .contact(new Contact()
                                .name("Soporte Técnico")
                                .email("soporte@midominio.com")
                                .url("https://www.midominio.com/contacto"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html"))
                        .termsOfService("https://www.midominio.com/terms"));
    }
}