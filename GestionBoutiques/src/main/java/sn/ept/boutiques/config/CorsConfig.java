package sn.ept.boutiques.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/** Autorise le client Angular (ng serve) a appeler l'API. */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    private final String origine;

    public CorsConfig(@Value("${app.cors.origine}") String origine) {
        this.origine = origine;
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**").allowedOrigins(origine).allowedMethods("GET", "POST");
    }
}
