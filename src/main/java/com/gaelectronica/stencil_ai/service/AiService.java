package com.gaelectronica.stencil_ai.service;

import com.gaelectronica.stencil_ai.config.OpenRouterProperties;
import com.gaelectronica.stencil_ai.dto.AiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class AiService {

    private static final Logger log = LoggerFactory.getLogger(AiService.class);

    private final RestClient restClient;
    private final String model;

    public AiService(RestClient openRouterRestClient, OpenRouterProperties props) {
        this.restClient = openRouterRestClient;
        this.model = props.model();
        log.info("AiService inicializado con modelo: {}", model);
    }

    public AiResponse preguntar(String pregunta) {
        log.debug("Enviando pregunta: {}", pregunta);

        String body = """
                {
                    "model": "%s",
                    "messages": [
                        {
                            "role": "user",
                            "content": "%s"
                        }
                    ]
                }
                """.formatted(model, pregunta);

        log.debug("Request body: {}", body);

        AiResponse response = restClient.post()
                .uri("/chat/completions")
                .header("Content-Type", "application/json")
                .body(body)
                .retrieve()
                .body(AiResponse.class);

        log.debug("Response recibida - modelo: {}, tokens: {}",
                response.model(),
                response.usage() != null ? response.usage().totalTokens() : "N/A");

        return response;
    }
}
