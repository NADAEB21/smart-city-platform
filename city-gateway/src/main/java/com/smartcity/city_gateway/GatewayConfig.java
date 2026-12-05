package com.smartcity.city_gateway;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
            // 1. Report Service (REST) -> Localhost 8081
            .route("report-service", r -> r.path("/api/reports/**")
                .uri("http://localhost:8081"))
            
            // 2. Utility Service (SOAP) -> Localhost 8082
            .route("utility-service", r -> r.path("/ws/**")
                .uri("http://localhost:8082"))
            
            // 3. Event Service (GraphQL) -> Localhost 8083
            .route("event-service", r -> r.path("/graphql/**")
                .uri("http://localhost:8083"))
            
            // 4. Orchestrator Service (Dashboard) -> Localhost 8085
            .route("orchestrator-service", r -> r.path("/api/citizen/**")
                .uri("http://localhost:8085"))
            .build();
    }

    // THE "NUCLEAR" CORS FILTER - Forces headers onto every response
    @Bean
    public WebFilter corsFilter() {
        return (ServerWebExchange ctx, WebFilterChain chain) -> {
            ServerHttpRequest request = ctx.getRequest();
            ServerHttpResponse response = ctx.getResponse();
            HttpHeaders headers = response.getHeaders();

            // 1. Handle Preflight (OPTIONS) - The browser "Check"
            if (request.getMethod() == HttpMethod.OPTIONS) {
                headers.set("Access-Control-Allow-Origin", request.getHeaders().getOrigin()); // Reflect origin
                headers.set("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
                headers.set("Access-Control-Max-Age", "3600");
                headers.set("Access-Control-Allow-Headers", "*");
                headers.set("Access-Control-Allow-Credentials", "true");
                response.setStatusCode(HttpStatus.OK);
                return Mono.empty();
            }

            // 2. Handle Normal Requests - Add headers to the response
            return chain.filter(ctx).then(Mono.fromRunnable(() -> {
                String origin = request.getHeaders().getOrigin();
                if (origin != null) {
                    headers.set("Access-Control-Allow-Origin", origin);
                } else {
                    headers.set("Access-Control-Allow-Origin", "*");
                }
                headers.set("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
                headers.set("Access-Control-Allow-Headers", "*");
                headers.set("Access-Control-Allow-Credentials", "true");
            }));
        };
    }
}