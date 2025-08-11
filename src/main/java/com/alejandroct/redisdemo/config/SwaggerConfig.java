package com.alejandroct.redisdemo.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(
        info = @Info(
                title = "Redis API",
                description = "<h3> Redis usage API example </h3> <p>CRUD actions with redis cache and db access with 2s delay</p>",
                version = "1.0.0",
                contact = @Contact(
                        name = "Alejandro C.",
                        url = "https://github.com/alejandroc21"
                )
        )
)
public class SwaggerConfig {
}
