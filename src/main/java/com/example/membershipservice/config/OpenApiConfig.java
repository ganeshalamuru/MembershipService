package com.example.membershipservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.tags.Tag;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI membershipOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Membership Service API")
                        .description("Backend API for the Membership Program — manage plans, tiers, and user subscriptions.")
                        .version("1.0.0")
                        .contact(new Contact().name("Membership Team")))
                .tags(List.of(
                        new Tag().name("Plans").description("Browse active membership plans and their benefits"),
                        new Tag().name("Tiers").description("Browse membership tier configurations and criteria"),
                        new Tag().name("Subscriptions").description("Subscribe, upgrade, downgrade, cancel, and view membership history"),
                        new Tag().name("Users").description("Register users and update order statistics"),
                        new Tag().name("Admin - Plans").description("Admin: create, update, and manage plans and benefits"),
                        new Tag().name("Admin - Tiers").description("Admin: update tier eligibility criteria at runtime")
                ));
    }
}
