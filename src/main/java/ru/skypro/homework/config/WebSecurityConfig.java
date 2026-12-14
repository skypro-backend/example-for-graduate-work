package ru.skypro.homework.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import ru.skypro.homework.repositories.UsersRepository;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity // пригодится для @PreAuthorize
public class WebSecurityConfig {

    private static final String[] AUTH_WHITELIST = {
            "/swagger-resources/**",
            "/swagger-ui.html",
            "/v3/api-docs",
            "/webjars/**",
            "/login",
            "/register",
            "/images/**"
    };

    private static final String[] PUBLIC_RECORD = {
            "/ads", "/ads/{id}", "/ads/{id}/comments"
    };

    @Bean
    public UserDetailsService userDetailsService(UsersRepository r) {
        return email -> r.findByEmail(email)
                .map(u -> org.springframework.security.core.userdetails.User.builder()
                        .username(u.getEmail())
                        .password(u.getPassword())
                        .roles(u.getRole().name()) // проверки hasRole('ADMIN') и @PreAuthorize("hasRole('ADMIN')")
                        .build())
                .orElseThrow(() -> new UsernameNotFoundException("userDetailsService: email \"" + email + "\" не найден"));
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable) // отключает проверку CSRF-токена
                .cors(Customizer.withDefaults()) //Вкл поддержку CORS, чтобы localhost:3000 мог делать запросы на localhost:8080. По умолчанию это запрещено для защиты от CSRF-атак,
                // Customizer.withDefaults() - стандартная конфигурация/рабочая заглушка, подхватит бин CorsConfigurationSource
                .authorizeHttpRequests( // кого куда пускать
                        a -> a
                                        .requestMatchers(AUTH_WHITELIST) //запрос на путь из AUTH_WHITELIST
                                        .permitAll() //пропустит
                                        .requestMatchers(HttpMethod.GET, PUBLIC_RECORD) //пропуск без авторизации. только get
                                        .permitAll()
                                        .anyRequest()
                                        .authenticated()) // «открытый хвост»
                .httpBasic(Customizer.withDefaults()) // реализует аутентификацию без заморочек с токенами и прочим
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS)); // управление сессиями. STATELESS - без сохранения состояния, т.е. каждый запрос должен содержать всю необходимую информацию для аутентификации
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}
