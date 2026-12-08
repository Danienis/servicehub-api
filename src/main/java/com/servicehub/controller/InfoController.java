package com.servicehub.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

/** Informações públicas da API (usado para verificar se ela está no ar). */
@RestController
@RequestMapping("/api/v1/info")
@Tag(name = "Info", description = "Status e versão da API (rota pública)")
@SecurityRequirements
public class InfoController {

    private final String applicationName;
    private final String version;

    public InfoController(@Value("${spring.application.name:servicehub-api}") String applicationName,
                          @Value("${servicehub.version:1.0.0}") String version) {
        this.applicationName = applicationName;
        this.version = version;
    }

    @GetMapping
    @Operation(summary = "Status da API", description = "Retorna status OK, nome e versão da API.")
    public Map<String, Object> info() {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", "OK");
        body.put("name", applicationName);
        body.put("version", version);
        body.put("message", "ServiceHub API no ar");
        return body;
    }
}
