
package senai499.com.br.paoefelicidade.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            LoginSuccessHandler loginSuccessHandler) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth

                        // PÁGINAS PÚBLICAS
                        .requestMatchers(
                                "/", "/index", "/login", "/cadastro",
                                "/cliente/cadastro", "/acesso-negado",
                                "/css/**", "/js/**", "/img/**",
                                "/images/**", "/favicon.ico",
                                "/uploads/produtos/**"
                        ).permitAll()

                        // CARDÁPIO E CATÁLOGO PÚBLICOS
                        .requestMatchers(
                                "/cardapio", "/cardapio/**",
                                "/catalogo", "/catalogo/**",
                                "/servicos", "/servicos/**"
                        ).permitAll()

                        // ADMINISTRADOR
                        .requestMatchers(
                                "/dashboard", "/dashboard/**",
                                "/admin/funcionarios", "/admin/funcionarios/**",
                                "/admin/vendas", "/admin/vendas/**"
                        ).hasRole("ADMIN")

                        // PRODUTOS
                        .requestMatchers(
                                "/produtos", "/produtos/**",
                                "/admin/produtos", "/admin/produtos/**",
                                "/funcionario/produtos", "/funcionario/produtos/**"
                        ).hasAnyRole("ADMIN", "FUNCIONARIO")

                        // FUNCIONÁRIO
                        .requestMatchers(
                                "/funcionario", "/funcionario/**",
                                "/pedidos", "/pedidos/**"
                        ).hasAnyRole("ADMIN", "FUNCIONARIO")

                        // CLIENTE
                        .requestMatchers(
                                "/cliente", "/cliente/**"
                        ).hasRole("CLIENTE")

                        // PERFIL
                        .requestMatchers(
                                "/perfil", "/perfil/**"
                        ).authenticated()

                        // GERENCIAMENTO DE CLIENTES
                        .requestMatchers(
                                "/admin/clientes", "/admin/clientes/**"
                        ).hasAnyRole("ADMIN", "FUNCIONARIO")

                        // DEMAIS ROTAS
                        .anyRequest().denyAll()
                )

                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .usernameParameter("email")
                        .passwordParameter("senha")
                        .failureUrl("/login?erro")
                        .successHandler(loginSuccessHandler)
                        .permitAll()
                )

                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?sair")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                )

                .exceptionHandling(exception -> exception
                        .accessDeniedPage("/acesso-negado")
                );

        return http.build();
    }
}
