package com.cptrans.consulta.placa.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.cptrans.consulta.placa.enums.AutoridadeEnum;
import com.cptrans.consulta.placa.modules.auth.service.AuthService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final CookieBearerTokenResolver tokenResolver;

    @Value("${app.cors.allowed-origins}")
    private List<String> allowedOrigins;

    /**
     * Cria a cadeia de filtros de segurança para autenticar as requisições HTTP.
     * A cadeia de filtros adiciona o filtro de autenticação JWT antes do filtro de autenticação de usuario e senha.
     * Todos os endpoints listados abaixo não precisam de autenticação.
     * Os endpoints que não estão listados abaixo precisam de autenticação.
     * @return a cadeia de filtros de segurança configurada para autenticar as requisições HTTP.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .cors(withDefaults -> withDefaults.configurationSource(corsConfigurationSource()))
            .authorizeHttpRequests(auth -> auth
                 .requestMatchers(
                    "/swagger-ui/**",
                    "/swagger-ui.html",
                    "/v3/api-docs/**",
                    "/v3/api-docs.yaml",
                         "/admin/veiculos/import",
                         "/admin/veiculos/import/registros"
                ).permitAll()
                .anyRequest().authenticated()
            )
            .oauth2ResourceServer(oauth ->
                        oauth
                            .bearerTokenResolver(tokenResolver)
                            .jwt(jwt ->
                                jwt.jwtAuthenticationConverter(
                                        jwtAuthenticationConverter()
                                )
                        )
            );

        return http.build();
    }

    /**
     * Providencia uma fonte de configuração CORS para a aplicação (CorsConfigurationSource).
     * Permite origens especificadas na propriedade "app.cors.allowed-origins" do arquivo de configuração da aplicação.
     * Permite os seguintes métodos: GET, PATCH, POST, PUT, DELETE, OPTIONS.
     * Permite os seguintes headers: Authorization, Content-Type, Cache-Control, Last-Event-ID.
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration corsConfig = new CorsConfiguration();

        corsConfig.setAllowedOriginPatterns(allowedOrigins);

        corsConfig.setAllowedMethods(List.of(
            "GET",
            "POST",
            "PUT",
            "PATCH",
            "DELETE",
            "OPTIONS"
        ));

        corsConfig.setAllowedHeaders(List.of(
            "Authorization",
            "Content-Type",
            "Cache-Control",
            "Last-Event-ID",
            "ngrok-skip-browser-warning"
        ));

        corsConfig.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", corsConfig);

        return source;
    }

    /**
     * Retorna o gerenciador de autenticação da API.
     * Este gerenciador é responsável por verificar se o usuário e senha informados na requisição
     * HTTP são válidos e carregar o usuário autenticado no contexto de segurança da API.
     * Se a autenticação for bem sucedida, coloca o usuário autenticado no contexto de segurança da API.
     * Se a autenticação falhar, lança uma exceção de tipo AuthenticationException.
     * 
     * @param config a configuração de autenticação da API
     * @return o gerenciador de autenticação da API
     * @throws Exception se ocorrer um erro durante a configuração do gerenciador de autenticação
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
  
    /**
     * Retorna um gerador de hash para senhas na API.
     * Este gerador utiliza o algoritmo de hash BCrypt para gerar senhas.
     * 
     * @return o gerador de hash para senhas da API
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {

        JwtAuthenticationConverter converter =
                new JwtAuthenticationConverter();

        converter.setJwtGrantedAuthoritiesConverter(jwt -> {

            Set<GrantedAuthority> authorities = new HashSet<>();

            // ROLE baseada na autoridade
            String autoridade = jwt.getClaim("autoridade");

            if (autoridade != null) {
                authorities.add(
                        new SimpleGrantedAuthority(
                                 autoridade
                        )
                );
            }

            // Permissões customizadas
            Object permissoesClaim =
                    jwt.getClaim("permissoes");

            if (permissoesClaim != null) {

                Set<String> permissoes =
                        AuthService.getRolesFromPermissoes(AuthService.getPermissoesDoToken(permissoesClaim)).stream().map(AutoridadeEnum::name).collect(Collectors.toSet());

                authorities.addAll(
                        permissoes.stream()
                                .map(SimpleGrantedAuthority::new)
                                .collect(Collectors.toSet())
                );
            }

            return authorities;
        });

        return converter;
    }

}