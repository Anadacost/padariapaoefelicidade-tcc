
package senai499.com.br.paoefelicidade.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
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
                                "/admin/vendas", "/admin/vendas/**",
                                "/admin/produtos", "/admin/produtos/**"
                        ).hasRole("ADMIN")

                        // CONSULTA DE PRODUTOS
                        // ADMIN e FUNCIONÁRIO podem consultar
                        .requestMatchers(
                                HttpMethod.GET,
                                "/produtos",
                                "/produtos/detalhes/**"
                        ).hasAnyRole("ADMIN", "FUNCIONARIO")

                        // DEMAIS OPERAÇÕES DE PRODUTOS
                        // Somente ADMIN pode cadastrar, editar,
                        // atualizar, ativar ou inativar
                        .requestMatchers(
                                "/produtos", "/produtos/**"
                        ).hasRole("ADMIN")

                        // ROTAS ANTIGAS DE GERENCIAMENTO DO FUNCIONÁRIO
                        // Somente ADMIN pode acessar essas rotas
                        .requestMatchers(
                                "/funcionario/produtos",
                                "/funcionario/produtos/**"
                        ).hasRole("ADMIN")

                        // FUNCIONÁRIO E PEDIDOS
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

                        // BLOQUEAR ROTAS NÃO CONFIGURADAS
                        .anyRequest().denyAll()
                )

                // LOGIN
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .usernameParameter("email")
                        .passwordParameter("senha")
                        .failureUrl("/login?erro")
                        .successHandler(loginSuccessHandler)
                        .permitAll()
                )

                // LOGOUT
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?sair")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                )

                // ACESSO NEGADO
                .exceptionHandling(exception -> exception
                        .accessDeniedPage("/acesso-negado")
                );

        return http.build();
    }
}
