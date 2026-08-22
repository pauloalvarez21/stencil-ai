package com.gaelectronica.stencil_ai.controller;

import com.gaelectronica.stencil_ai.config.OpenRouterProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class HealthController {

    private final OpenRouterProperties props;

    public HealthController(OpenRouterProperties props) {
        this.props = props;
    }

    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of(
                "status", "UP",
                "timestamp", LocalDateTime.now(),
                "service", "stencil-ai",
                "model", props.model() != null ? props.model() : "not configured"
        );
    }
}
