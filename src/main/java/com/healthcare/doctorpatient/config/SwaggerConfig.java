package com.healthcare.doctorpatient.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI doctorPatientOpenAPI() {

        Server localServer = new Server();
        localServer.setUrl("http://localhost:8080");
        localServer.setDescription("Local Development Server");

        return new OpenAPI()
                .servers(List.of(localServer))
                .info(new Info()
                        .title("Doctor Patient Management System REST API")
                        .version("v1.0.0")
                        .description("""
                                This REST API allows clients to manage
                                doctors and patients.

                                Features:
                                • Add Doctor
                                • Get Doctor
                                • Update Doctor
                                • Delete Doctor
                                • Search Doctor
                                """)
                        .contact(new Contact()
                                .name("Keshar Jahan")
                                .email("kmkeshar.jahan786@gmail.com")
                                .url("https://github.com/Keshar-Jahan"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")));
    }
}