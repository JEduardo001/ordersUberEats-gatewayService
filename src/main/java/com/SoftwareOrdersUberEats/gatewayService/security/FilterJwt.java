package com.SoftwareOrdersUberEats.gatewayService.security;

import com.SoftwareOrdersUberEats.gatewayService.service.JwtService;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
public class FilterJwt implements WebFilter {

    private final JwtService jwtService;

    public FilterJwt(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        String authHeader = exchange.getRequest()
                .getHeaders()
                .getFirst("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return chain.filter(exchange);
        }

        String token = authHeader.substring(7);
        String username = jwtService.getUsername(token);

        if (username == null || jwtService.isTokenExpired(token)) {
            return chain.filter(exchange)
                    .contextWrite(ReactiveSecurityContextHolder.clearContext());
        }
        Authentication auth = new UsernamePasswordAuthenticationToken(username, null, List.of());


        return chain.filter(exchange) .contextWrite(ReactiveSecurityContextHolder.withAuthentication(auth));
    }
}
