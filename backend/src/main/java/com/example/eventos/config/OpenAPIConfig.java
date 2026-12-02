package com.example.eventos.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {

    private static final String ESQUEMA = "bearerAuth";

    @Bean
    public OpenAPI customOpenAPI() {
        // Habilita o botão "Authorize" do Swagger UI para informar o token
        SecurityScheme jwt = new SecurityScheme()
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT");

        return new OpenAPI()
                .info(new Info()
                        .title("Gerenciador de Eventos API")
                        .version("1.0.0")
                        .description("API REST para gerenciar eventos e participantes. " +
                                "Faça login em /auth/login e informe o token em Authorize."))
                .components(new Components().addSecuritySchemes(ESQUEMA, jwt))
                .addSecurityItem(new SecurityRequirement().addList(ESQUEMA));
    }
}
