package sn.ept.boutiques;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class GestionBoutiquesApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestionBoutiquesApplication.class, args);
    }
}
