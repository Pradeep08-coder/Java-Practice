import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SpringBootHelloController {
    public static void main(String[] args) {
        SpringApplication.run(SpringBootHelloController.class, args);
    }

    @GetMapping("/")
    public String home() {
        return "Hello from Spring Boot!";
    }
}

// Requires a Spring Boot project with the spring-boot-starter-web dependency.