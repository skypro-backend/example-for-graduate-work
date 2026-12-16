package ru.skypro.homework.config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import ru.skypro.homework.filter.BasicAuthCorsFilter;

import java.util.List;

/**
 * Конфигурация Spring Security: цепочка фильтров, правила доступа и энкодер паролей.
 */
@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class WebSecurityConfig {

    public static final String[] AUTH_WHITELIST = {
            "/register",
            "/login",
            "/swagger-ui/**",
            "/v3/api-docs/**"
    };

    /**
     * Регистрирует CORS-фильтр ПЕРВЫМ в цепочке сервлет-фильтров,
     * чтобы preflight (OPTIONS) получал CORS-заголовки до Spring Security.
     *
     * @return регистрация фильтра с максимальным приоритетом
     */
    @Bean
    public FilterRegistrationBean<BasicAuthCorsFilter> corsFilterRegistration() {
        FilterRegistrationBean<BasicAuthCorsFilter> registration =
                new FilterRegistrationBean<>(new BasicAuthCorsFilter());
        registration.addUrlPatterns("/*");
        registration.setOrder(Ordered.HIGHEST_PRECEDENCE);
        return registration;
    }

    /**
     * Источник конфигурации CORS для Spring Security.
     *
     * @return настроенный {@link CorsConfigurationSource}
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("http://localhost:3000"));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

    /**
     * Цепочка фильтров безопасности: правила доступа к эндпоинтам.
     *
     * @param http билдер конфигурации безопасности
     * @return собранная {@link SecurityFilterChain}
     * @throws Exception при ошибке построения цепочки
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf().disable()
                .cors().and()
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and()
                .authorizeRequests()
                .antMatchers(AUTH_WHITELIST).permitAll()
                .antMatchers(HttpMethod.GET, "/ads/me").authenticated()
                .antMatchers(HttpMethod.GET, "/ads/**").permitAll()
                .antMatchers(HttpMethod.GET, "/users/*/image").permitAll()
                .antMatchers("/**").hasAnyRole("USER", "ADMIN")
                .and()
                .httpBasic();
        return http.build();
    }

    /**
     * Энкодер паролей BCrypt.
     *
     * @return экземпляр {@link BCryptPasswordEncoder}
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}