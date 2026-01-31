package com.SoftwareOrdersUberEats.gatewayService.log;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;
import java.util.UUID;

@Component
public class FilterLoggin implements WebFilter {

    private static final Logger logger = LoggerFactory.getLogger(FilterLoggin.class);
    private static final String CORRELATION_HEADER = "X-Correlation-Id";

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        String id = UUID.randomUUID().toString();

        ServerWebExchange mutatedExchange = exchange.mutate()
                .request(exchange.getRequest().mutate()
                        .header(CORRELATION_HEADER, id)
                        .build())
                .build();

        mutatedExchange.getResponse().getHeaders().add(CORRELATION_HEADER, id);

        logger.info("[ID:{}] Request received at Gateway: {} {}", id,
                exchange.getRequest().getMethod(),
                exchange.getRequest().getPath());

        return chain.filter(mutatedExchange);
    }
}