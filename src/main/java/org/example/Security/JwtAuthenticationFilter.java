package org.example.Security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class   JwtAuthenticationFilter extends OncePerRequestFilter {

    // JwtService и UserDetailsService
    // Сервисы для работы с JWT (генерация/валидация токена) и загрузки пользовательских данных по логину.
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {
        //Получение заголовка "Authorization"
        //   Извлекается заголовок, где должен находиться JWT-токен в формате:
        //   `Authorization: Bearer <token>`
        final String authHeader = request.getHeader("Authorization");
        final String jwt;
        final String userLogin;

// Проверка формата заголовка
//   Если заголовка нет или он не начинается с "Bearer ", фильтр не занимается обработкой — пропускает запрос дальше.
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {

            //Передача управления следующему фильтру
            //   Если токена нет — отдаем выполнение следующему фильтру в цепочке (`FilterChain`).
            filterChain.doFilter(request, response);
            return;
        }
// Извлечение токена JWT
//   Обрезается "Bearer" (7 символов) — получается сам токен.
        jwt = authHeader.substring(7);
        //Извлечение логина пользователя из токена
        //   `jwtService.extractUsername(jwt)` — получаем имя пользователя из содержимого токена.
        userLogin = jwtService.extractUsername(jwt);

        // Проверка: пользователь найден, в контексте нет аутентифицированного пользователя
        //   Не пускаем дальше, если пользователь уже аутентифицирован (дважды не аутентифицируем).
        if (userLogin != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            // Загрузка данных пользователя
            //    По логину получаем `UserDetails` из сервиса.
            UserDetails userDetails = this.userDetailsService.loadUserByUsername(userLogin);
            //. Валидация токена
            //    Проверяем, действительно ли токен валиден и принадлежит этому пользователю.
            if (jwtService.isTokenValid(jwt, userDetails)) {
                //Создание токена аутентификации
                //    Новый объект `UsernamePasswordAuthenticationToken` для передачи информации о пользователе в SecurityContext
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );
                // Установка информации о пользователе в контекст безопасности
                //    Устанавливаем в `SecurityContextHolder` информацию о пользователе — теперь система знает, что пользователь аутентифицирован.
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }
        // Дальнейшая обработка запроса
        //    Передаем запрос дальше по цепочке фильтров — уже под контекстом аутентифицированного пользователя.
        filterChain.doFilter(request, response);
    }
}
/**
 * Класс `JwtAuthenticationFilter` — это фильтр, который перехватывает HTTP-запросы, извлекает JWT-токен из заголовков,
 * проверяет его валидность и, если всё ок, аутентифицирует пользователя для дальнейшей работы приложения.
 * <p>
 * Чуть подробнее:
 * - Обычно этот фильтр вызывается для каждого запроса.
 * - Он ищет JWT-токен (например, в заголовке `Authorization`).
 * - Проверяет подлинность и срок действия токена.
 * - Если токен валиден, создает объект пользователя (Authentication) и помещает его в контекст безопасности (`SecurityContext`).
 * - Это позволяет Spring Security (или другому фреймворку) узнать, что пользователь аутентифицирован.
 * <p>
 * Примерная роль:
 * `JwtAuthenticationFilter` — "охрана на входе", которая пропускает внутрь только тех, кто предъявил действительный JWT-токен.
 */