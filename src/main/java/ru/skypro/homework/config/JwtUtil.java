package ru.skypro.homework.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.util.Date;
import java.util.Map;

/**
 * Утилита для работы с JWT токенами.
 * Генерирует, валидирует и извлекает данные из JWT.
 */
public class JwtUtil {

    /** Секретный ключ для подписи токенов (Base64) */
    private static final String SECRET_KEY = "dGVzdC1zZWNyZXQta2V5LWZvci1qd3QtdG9rZW4tc2lnbmluZy1wdXJwb3Nlcy1vbmx5";

    /** Время жизни токена в миллисекундах (1 час) */
    private static final long EXPIRATION_TIME = 3600000;

    /**
     * Генерирует JWT токен для пользователя.
     * @param username имя пользователя
     * @param role роль пользователя
     * @return JWT токен
     */
    public static String generateToken(String username, String role) {
        return Jwts.builder()
                .setSubject(username)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(getSignInKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * Извлекает имя пользователя из токена.
     * @param token JWT токен
     * @return имя пользователя
     */
    public static String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    /**
     * Извлекает роль из токена.
     * @param token JWT токен
     * @return роль пользователя
     */
    public static String extractRole(String token) {
        return extractAllClaims(token).get("role", String.class);
    }

    /**
     * Проверяет валидность токена.
     * @param token JWT токен
     * @return true если токен валиден
     */
    public static boolean isTokenValid(String token) {
        try {
            Claims claims = extractAllClaims(token);
            return !claims.getExpiration().before(new Date());
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Извлекает все claims из токена.
     * @param token JWT токен
     * @return Claims объект
     */
    private static Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSignInKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    /**
     * Получает ключ подписи.
     * @return Key объект
     */
    private static Key getSignInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
