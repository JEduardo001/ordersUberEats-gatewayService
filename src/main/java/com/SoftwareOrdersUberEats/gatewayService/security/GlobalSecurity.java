package com.SoftwareOrdersUberEats.gatewayService.security;

import com.SoftwareOrdersUberEats.gatewayService.log.FilterLoggin;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.SecurityWebFiltersOrder;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class GlobalSecurity {

    private final FilterJwt filterJwt;
    private final FilterLoggin filterLoggin;

    public GlobalSecurity(FilterJwt filterJwt, FilterLoggin filterLoggin) {
        this.filterJwt = filterJwt;
        this.filterLoggin = filterLoggin;
    }

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authorizeExchange(ex -> ex
                        .pathMatchers("/auth/login", "/auth/register").permitAll()
                        .anyExchange().authenticated()
                )
                .addFilterBefore(filterLoggin, SecurityWebFiltersOrder.FIRST)
                .addFilterAt(filterJwt, SecurityWebFiltersOrder.AUTHENTICATION)
                .build();
    }
}