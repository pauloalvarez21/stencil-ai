package com.gaelectronica.stencil_ai.controller;

import com.gaelectronica.stencil_ai.dto.AiRequest;
import com.gaelectronica.stencil_ai.dto.AiResponse;
import com.gaelectronica.stencil_ai.service.AiService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/preguntar")
    public AiResponse preguntar(@RequestParam String pregunta) {
        return aiService.preguntar(pregunta);
    }

    @PostMapping("/preguntar")
    public AiResponse preguntar(@RequestBody AiRequest request) {
        return aiService.preguntar(request.pregunta());
    }
}
