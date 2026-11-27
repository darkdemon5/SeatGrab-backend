package com.daas.seatgrabbackend.security;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.SessionManagementConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;

@Configuration
public class SecurityConfig {

  @Bean
  public DaoAuthenticationProvider authenticationProvider(
      SeatGrabDetailsProviderService userDetailService, PasswordEncoder passwordEncoder) {

    DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailService);
    provider.setPasswordEncoder(passwordEncoder);

    return provider;
  }

  @Bean
  public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration)
      throws Exception {
    return configuration.getAuthenticationManager();
  }

  @Bean
  public SecurityContextRepository securityContextRepository() {
    return new HttpSessionSecurityContextRepository();
  }

  @Bean
  SecurityFilterChain securityFilterChain(
      HttpSecurity http,
      DaoAuthenticationProvider authenticationProvider,
      SecurityContextRepository securityContextRepository) {

    http
        //                .csrf(AbstractHttpConfigurer::disable)
        //                .csrf(csrf -> csrf.ignoringRequestMatchers("/api/user/signup",
        //                        "/api/user/signin",
        //                        "/api/owner/signup",
        //                        "/api/owner/signin"))
        .authenticationProvider(authenticationProvider)
        .securityContext(context -> context.securityContextRepository(securityContextRepository))
        .sessionManagement(
            session ->
                session
                    .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                    .sessionFixation(SessionManagementConfigurer.SessionFixationConfigurer::migrateSession)
                    .maximumSessions(1)
                    .maxSessionsPreventsLogin(false)
                    .expiredSessionStrategy(
                        event -> {
                          event
                              .getResponse()
                              .sendError(
                                  HttpServletResponse.SC_UNAUTHORIZED,
                                  "Session expired. Please log in again.");
                        }))
        .logout(
            logout ->
                logout
                    .logoutUrl("/api/logout")
                    .invalidateHttpSession(true)
                    .clearAuthentication(true)
                    .deleteCookies("JSESSIONID")
                    .logoutSuccessHandler(
                        (request, response, authentication) ->
                            response.setStatus(HttpServletResponse.SC_NO_CONTENT)))
        .exceptionHandling(
            exceptions ->
                exceptions
                    .authenticationEntryPoint(
                        (request, response, authException) ->
                            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized"))
                    .accessDeniedHandler(
                        (request, response, accessDeniedException) ->
                            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied")))
        .authorizeHttpRequests(
            auth ->
                auth.requestMatchers(
                        "/api/user/signup",
                        "/api/user/signin",
                        "/api/owner/signup",
                        "/api/owner/signin")
                    .permitAll()
                    .requestMatchers(HttpMethod.GET, "/api/csrfT", "/api/http/csrf")
                    .permitAll()
                    .requestMatchers("/api/owner/**")
                    .hasRole("OWNER")
                    .requestMatchers("/api/user/**")
                    .hasRole("USER")
                    .anyRequest()
                    .authenticated());

    return http.build();
    //        http
    //                .csrf(AbstractHttpConfigurer::disable)
    //                .authorizeHttpRequests(auth -> auth
    //                        .requestMatchers(HttpMethod.POST, "/api/owner/**", "/api/user/**")
    //                        .permitAll()
    //                        .requestMatchers(HttpMethod.GET, "/api/owner/**", "/api/user/**")
    //                        .permitAll()
    //                    .anyRequest().authenticated())
    //                .httpBasic(Customizer.withDefaults());

  }
}
