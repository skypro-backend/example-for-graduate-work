package ru.skypro.homework.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import javax.validation.constraints.NotNull;

import static org.springframework.security.config.http.SessionCreationPolicy.STATELESS;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
/** Конфигурация Spring Security: цепочка фильтров, правила доступа и энкодер паролей. */
public class WebSecurityConfig {

    public static final String[] AUTH_WHITELIST = {
            "/register",
            "/login",
            "/swagger-ui/**",
            "/v3/api-docs/**"
    };

    @Bean
    public SecurityFilterChain filterChain(@NotNull HttpSecurity http) throws Exception {
        http
                .csrf().disable()
                .cors().and()
                .sessionManagement().sessionCreationPolicy(STATELESS).and()
                .authorizeRequests()
                .antMatchers(AUTH_WHITELIST).permitAll()
                // /ads/me требует авторизацию (там authentication.getName()) — ДО permitAll
                .antMatchers(HttpMethod.GET, "/ads/me").authenticated()
                // все GET объявлений и их картинок/комментариев — публичные (требование наставника)
                .antMatchers(HttpMethod.GET, "/ads/**").permitAll()
                // аватары пользователей — публичный GET (фронт показывает в списках)
                .antMatchers(HttpMethod.GET, "/users/*/image").permitAll()
                // не-GET на /ads и /users — только USER/ADMIN
                .antMatchers("/ads/**", "/users/**").hasAnyRole("USER", "ADMIN")
                .anyRequest().authenticated()
                .and()
                .httpBasic();
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}