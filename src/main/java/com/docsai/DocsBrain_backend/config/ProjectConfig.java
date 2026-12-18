package com.docsai.DocsBrain_backend.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProjectConfig {
    @Bean
    public OpenAPI openAPI(){

        return new OpenAPI()
                  .info(
                          new Info()
                                  .title("DocsBrain-AI document intelligence and rag backend")


                                  .version("1.0.0")
                                  .contact(
                                          new Contact()
                                                  .name("brain Technology")
                                                  .email("brainsupport@techonoloies.com")

                                  )
                   );
    }
}
