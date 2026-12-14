package ru.skypro.homework.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Paths;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Value("${app.upload.dir}")
    private String uploadDir;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        registry.addResourceHandler("/images/**")
                .addResourceLocations(Paths.get(uploadDir).toAbsolutePath().toUri().toString())
        ;
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) { //глобальная настройки CORS, которую не нперехватывает
        registry.addMapping("/images/**").allowedOrigins("http://localhost:3000");
    }
}