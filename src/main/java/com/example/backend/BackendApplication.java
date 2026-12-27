package com.example.backend;

import java.util.Arrays;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class BackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}

	/**
	 * CORS para que el frontend (desplegado en otro origen, p. ej. un static
	 * site de Render) pueda consumir /api/**. Los orígenes se configuran con
	 * la variable CORS_ALLOWED_ORIGINS (separados por coma); por defecto se
	 * permiten todos, ya que la API no usa cookies ni autenticación.
	 */
	@Bean
	WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				String raw = System.getenv("CORS_ALLOWED_ORIGINS");
				String[] origins = (raw == null || raw.isBlank())
						? new String[] { CorsConfiguration.ALL }
						: Arrays.stream(raw.split(",")).map(String::trim).toArray(String[]::new);

				registry.addMapping("/api/**")
						.allowedOriginPatterns(origins)
						.allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
						.allowedHeaders("*");
			}
		};
	}

}
