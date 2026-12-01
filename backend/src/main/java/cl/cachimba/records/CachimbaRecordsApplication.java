package cl.cachimba.records;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@SecurityScheme(name="BearerJWT", type=SecuritySchemeType.HTTP, scheme="bearer", bearerFormat="JWT")
@SpringBootApplication
public class CachimbaRecordsApplication {
    public static void main(String[] args) {
        SpringApplication.run(CachimbaRecordsApplication.class, args);
    }
}
