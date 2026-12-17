package pl.edu.vistula.Project2AntonBushkov;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(info = @Info(
        title = "Products API for Vistula",
        version = "1.0",
        description = "Simple CRUD for products stored in H2 database"))
@SpringBootApplication
public class Project2AntonBushkovApplication {

    public static void main(String[] args) {
        SpringApplication.run(Project2AntonBushkovApplication.class, args);
    }
}
