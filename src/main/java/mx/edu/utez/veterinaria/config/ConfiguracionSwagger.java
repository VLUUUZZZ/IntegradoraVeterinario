package mx.edu.utez.veterinaria.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfiguracionSwagger {

    @Bean
    public OpenAPI documentacion() {
        return new OpenAPI().info(new Info()
                .title("API Sistema de Veterinaria")
                .version("0.2.0")
                .description("Avance: catálogos, insumos por lote, dueños, mascotas, agenda de citas y atención del veterinario"));
    }
}
