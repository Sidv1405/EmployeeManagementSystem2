package com.sidv.ems2.config;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Bean để mã hóa mật khẩu
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Bean định nghĩa các user và vai trò của họ
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        // Tạo 2 user trong bộ nhớ để demo
        UserDetails user = User.builder()
                .username("user")
                .password(passwordEncoder.encode("password123"))
                .roles("USER")
                .build();

        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin123"))
                .roles("USER", "ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user, admin);
    }

    // Bean cấu hình chuỗi bộ lọc bảo mật, nơi định nghĩa các quy tắc truy cập
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. Vô hiệu hóa CSRF vì chúng ta dùng API stateless
                .csrf(AbstractHttpConfigurer::disable)

                // 2. Cấu hình các quy tắc cho request
                .authorizeHttpRequests(authz -> authz
                        // Cho phép tất cả mọi người truy cập vào Swagger UI và tài liệu OpenAPI
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()

                        // Yêu cầu vai trò 'ADMIN' cho các phương thức DELETE trên các tài nguyên chính
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/departments/**", "/api/v1/employees/**").hasRole("ADMIN")

                        // Yêu cầu xác thực (là user hoặc admin) cho tất cả các request khác trong /api/v1/
                        .requestMatchers("/api/v1/**").authenticated()

                        // Mọi request không thuộc các quy tắc trên đều được cho phép (ví dụ: trang chủ,...)
                        .anyRequest().permitAll()
                )

                // 3. Sử dụng HTTP Basic Authentication (gửi username:password qua header)
                .httpBasic(withDefaults())

                // 4. Cấu hình session management là STATELESS, không tạo session phía server
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // 5. Xử lý lỗi truy cập bị từ chối với JSON response
                .exceptionHandling(exception -> exception
                        .accessDeniedHandler((request, response, accessDeniedException) -> {
                            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                            response.setContentType("application/json");
                            String json = """
                                    {
                                        "timestamp": "%s",
                                        "status": 403,
                                        "error": "Forbidden",
                                        "code": "ACCESS_DENIED",
                                        "message": "You do not have permission to access this resource"
                                    }
                                    """.formatted(java.time.LocalDateTime.now());
                            response.getWriter().write(json);
                        })
                );

        return http.build();
    }
}
