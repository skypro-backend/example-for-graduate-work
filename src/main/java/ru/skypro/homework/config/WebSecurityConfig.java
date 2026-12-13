package ru.skypro.homework.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import ru.skypro.homework.dto.Role;
import ru.skypro.homework.repositories.UsersRepository;

import java.util.List;
import java.util.Objects;

import static org.springframework.security.config.Customizer.withDefaults;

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
                .cors(Customizer.withDefaults()) //Вкл поддержку CORS, чтобы localhost:3000 мог делать запросы на localhost:8080. По умолчанию это запрещено для защиты от CSRF-атак, позже буду смотреть подробнее. Customizer.withDefaults() - стандартная конфигурация/рабочая заглушка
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


//public interface UserDetails {
//    Collection<? extends GrantedAuthority> getAuthorities(); // Полномочия (роли)
//    String getPassword(); // Зашифрованный пароль
//    String getUsername(); // Логин (email)
//    boolean isAccountNonExpired(); // Аккаунт не просрочен?
//    boolean isAccountNonLocked(); // Аккаунт не заблокирован?
//    boolean isCredentialsNonExpired(); // Пароль не просрочен?
//    boolean isEnabled(); // Аккаунт активен?
//}
