package br.leetjourney.productultra.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Value("${INSTANCE_NAME:unlnown}")
    private String instanceName;

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Product ultra API")
                        .version("1.0")
                        .description("API de catalogo de produto escalavel. Respondido por: " +
                                instanceName));
    }
}
