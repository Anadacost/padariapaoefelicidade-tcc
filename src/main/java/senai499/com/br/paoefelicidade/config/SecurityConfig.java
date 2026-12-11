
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

                        // ARQUIVOS ESTÁTICOS E PÁGINAS PÚBLICAS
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

                        // PEDIDOS E VENDAS
                        // ADMIN E FUNCIONÁRIO PODEM CONSULTAR E ALTERAR STATUS
                        .requestMatchers(
                                "/admin/vendas",
                                "/admin/vendas/**"
                        ).hasAnyRole("ADMIN", "FUNCIONARIO")

                        // ÁREA EXCLUSIVA DO ADMINISTRADOR
                        .requestMatchers(
                                "/dashboard", "/dashboard/**",
                                "/admin/funcionarios", "/admin/funcionarios/**",
                                "/admin/produtos", "/admin/produtos/**"
                        ).hasRole("ADMIN")

                        // PRODUTOS: CONSULTA E TELAS
                        .requestMatchers(
                                HttpMethod.GET,
                                "/produtos",
                                "/produtos/detalhes/**",
                                "/produtos/cadastro",
                                "/produtos/editar/**"
                        ).hasAnyRole("ADMIN", "FUNCIONARIO")

                        // PRODUTOS: CADASTRO E EDIÇÃO
                        .requestMatchers(
                                HttpMethod.POST,
                                "/produtos/salvar",
                                "/produtos/atualizar/**",
                                "/produtos/ativar/**",
                                "/produtos/inativar/**"
                        ).hasAnyRole("ADMIN", "FUNCIONARIO")

                        // DEMAIS ROTAS DE PRODUTOS
                        // INCLUI OPERAÇÕES DE ESTOQUE
                        .requestMatchers(
                                "/produtos",
                                "/produtos/**"
                        ).hasAnyRole("ADMIN", "FUNCIONARIO")

                        // PRODUTOS DO FUNCIONÁRIO
                        .requestMatchers(
                                "/funcionario/produtos",
                                "/funcionario/produtos/**"
                        ).hasAnyRole("ADMIN", "FUNCIONARIO")

                        // ÁREA DO FUNCIONÁRIO E PEDIDOS
                        .requestMatchers(
                                "/funcionario", "/funcionario/**",
                                "/pedidos", "/pedidos/**"
                        ).hasAnyRole("ADMIN", "FUNCIONARIO")

                        // ALTERAÇÃO DE SENHA DO CLIENTE
                        .requestMatchers(
                                "/cliente/senha"
                        ).hasRole("CLIENTE")

                        // DEMAIS ROTAS DO CLIENTE
                        .requestMatchers(
                                "/cliente", "/cliente/**"
                        ).hasRole("CLIENTE")

                        // PERFIL
                        .requestMatchers(
                                "/perfil", "/perfil/**"
                        ).hasAnyRole("ADMIN", "FUNCIONARIO", "CLIENTE")

                        // GERENCIAMENTO DE CLIENTES
                        .requestMatchers(
                                "/admin/clientes",
                                "/admin/clientes/**"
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
